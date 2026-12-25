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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class q33 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        int i;
        sf9 sf9Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((t33) obj3).g((String) obj2, (ProfilingResult) obj);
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
                        rk4.g(e, false);
                        try {
                            path.toFile().delete();
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                        }
                    }
                    filesMigrationService.b++;
                    if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                        cn.g3(new l53((Object) filesMigrationService, filesMigrationService.b, (byte) 9));
                        break;
                    }
                } else {
                    filesMigrationService.c(path.toFile(), file);
                    break;
                }
                break;
            case 2:
                ng9 ng9Var = (ng9) obj3;
                sf9 sf9Var2 = (sf9) obj2;
                Canvas canvas = (Canvas) obj;
                o54 o54Var = ng9Var.y;
                RectF rectF = o54Var.Q;
                WeakHashMap weakHashMap = o54Var.R;
                Paint paint = o54Var.c;
                long currentTimeMillis = System.currentTimeMillis() - o54.j0;
                while (i2 < sf9Var2.getChildCount()) {
                    View childAt = sf9Var2.getChildAt(i2);
                    if ((childAt instanceof rf9) && childAt.getVisibility() == 0) {
                        if (weakHashMap.containsKey(childAt)) {
                            f = 10.0f;
                            f2 = 2.5f;
                        } else {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(cn.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) cn.O(2.5f))));
                        }
                        String key = ((rf9) childAt).getKey();
                        if (key != null && (fArr = (float[]) o54Var.n.get(key)) != null) {
                            float b2 = o54.b(currentTimeMillis, fArr);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                float width = childAt.getWidth();
                                float height = childAt.getHeight();
                                i = i2;
                                float O = (int) cn.O(f2);
                                sf9Var = sf9Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + width) - O, (translationY + height) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), paint);
                                }
                                i2 = i + 1;
                                sf9Var2 = sf9Var;
                            }
                        }
                    }
                    i = i2;
                    sf9Var = sf9Var2;
                    i2 = i + 1;
                    sf9Var2 = sf9Var;
                }
                if (!ng9Var.d.M.isEmpty()) {
                    ng9Var.y.invalidate();
                    break;
                }
                break;
            default:
                String str = (String) obj2;
                c53 c53Var = ((bsa) obj3).b;
                eb0 eb0Var = new eb0(new fb0(((Integer) obj).intValue()));
                try {
                    c53.g.getClass();
                    c53.g(c53Var.b.b(str, "profiling-manager-info"), a53.a.H0(eb0Var));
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
