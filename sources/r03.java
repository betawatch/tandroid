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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        g49 g49Var;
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
                        ue4.g(e, false);
                        try {
                            path.toFile().delete();
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                        }
                    }
                    filesMigrationService.b++;
                    if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                        ol.d3(new en3((Object) filesMigrationService, filesMigrationService.b, (byte) 9));
                        break;
                    }
                } else {
                    filesMigrationService.c(path.toFile(), file);
                    break;
                }
                break;
            case 2:
                b59 b59Var = (b59) obj3;
                g49 g49Var2 = (g49) obj2;
                Canvas canvas = (Canvas) obj;
                q04 q04Var = b59Var.y;
                RectF rectF = q04Var.N;
                WeakHashMap weakHashMap = q04Var.O;
                Paint paint = q04Var.c;
                long currentTimeMillis = System.currentTimeMillis() - q04.g0;
                while (i2 < g49Var2.getChildCount()) {
                    View childAt = g49Var2.getChildAt(i2);
                    if ((childAt instanceof f49) && childAt.getVisibility() == 0) {
                        if (weakHashMap.containsKey(childAt)) {
                            f = 10.0f;
                            f2 = 2.5f;
                        } else {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(ol.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) ol.O(2.5f))));
                        }
                        String key = ((f49) childAt).getKey();
                        if (key != null && (fArr = (float[]) q04Var.n.get(key)) != null) {
                            float b2 = q04.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                float width = childAt.getWidth();
                                float height = childAt.getHeight();
                                i = i2;
                                float O = (int) ol.O(f2);
                                g49Var = g49Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + width) - O, (translationY + height) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, ol.M(f), ol.M(f), paint);
                                }
                                i2 = i + 1;
                                g49Var2 = g49Var;
                            }
                        }
                    }
                    i = i2;
                    g49Var = g49Var2;
                    i2 = i + 1;
                    g49Var2 = g49Var;
                }
                if (!b59Var.d.J.isEmpty()) {
                    b59Var.y.invalidate();
                    break;
                }
                break;
            default:
                String str = (String) obj2;
                c23 c23Var = ((rfa) obj3).b;
                h90 h90Var = new h90(new i90(((Integer) obj).intValue()));
                try {
                    c23.g.getClass();
                    c23.g(c23Var.b.b(str, "profiling-manager-info"), a23.a.P(h90Var));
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
