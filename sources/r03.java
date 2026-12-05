// default package

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.ProfilingResult;
import android.util.Log;
import android.view.View;
import j$.util.function.Consumer$-CC;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import org.telegram.messenger.FilesMigrationService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class r03 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        int i;
        r59 r59Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((u03) obj3).g((String) obj2, (ProfilingResult) obj);
                break;
            case 1:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj3;
                Path path = (Path) obj;
                boolean z = FilesMigrationService.c;
                File file = new File((File) obj2, path.getFileName().toString());
                if (!Files.isDirectory(path, new LinkOption[0])) {
                    try {
                        Files.move(path, file.toPath(), new CopyOption[0]);
                    } catch (Exception e) {
                        ef4.g(e, false);
                        try {
                            path.toFile().delete();
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                        }
                    }
                    filesMigrationService.b++;
                    if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                        pl.e3(new en3((Object) filesMigrationService, filesMigrationService.b, (byte) 9));
                        break;
                    }
                } else {
                    filesMigrationService.c(path.toFile(), file);
                    break;
                }
                break;
            case 2:
                l69 l69Var = (l69) obj3;
                r59 r59Var2 = (r59) obj2;
                Canvas canvas = (Canvas) obj;
                r04 r04Var = l69Var.y;
                RectF rectF = r04Var.N;
                WeakHashMap weakHashMap = r04Var.O;
                Paint paint = r04Var.c;
                long currentTimeMillis = System.currentTimeMillis() - r04.g0;
                while (i2 < r59Var2.getChildCount()) {
                    View childAt = r59Var2.getChildAt(i2);
                    if ((childAt instanceof q59) && childAt.getVisibility() == 0) {
                        if (weakHashMap.containsKey(childAt)) {
                            f = 10.0f;
                            f2 = 2.5f;
                        } else {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(pl.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) pl.O(2.5f))));
                        }
                        String key = ((q59) childAt).getKey();
                        if (key != null && (fArr = (float[]) r04Var.n.get(key)) != null) {
                            float b2 = r04.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                float width = childAt.getWidth();
                                float height = childAt.getHeight();
                                i = i2;
                                float O = (int) pl.O(f2);
                                r59Var = r59Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + width) - O, (translationY + height) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, pl.M(f), pl.M(f), paint);
                                }
                                i2 = i + 1;
                                r59Var2 = r59Var;
                            }
                        }
                    }
                    i = i2;
                    r59Var = r59Var2;
                    i2 = i + 1;
                    r59Var2 = r59Var;
                }
                if (!l69Var.d.J.isEmpty()) {
                    l69Var.y.invalidate();
                    break;
                }
                break;
            default:
                String str = (String) obj2;
                c23 c23Var = ((zga) obj3).b;
                i90 i90Var = new i90(new j90(((Integer) obj).intValue()));
                try {
                    c23.g.getClass();
                    c23.g(c23Var.b.b(str, "profiling-manager-info"), a23.a.i(i90Var));
                    break;
                } catch (IOException e3) {
                    Log.w("FirebaseCrashlytics", "Could not persist Profiling Manager info " + str, e3);
                }
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        byte b = this.a;
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
