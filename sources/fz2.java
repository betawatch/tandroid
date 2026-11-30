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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz2 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        int i;
        m29 m29Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((iz2) obj3).g((String) obj2, (ProfilingResult) obj);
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
                        ed4.g(e, false);
                        try {
                            path.toFile().delete();
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                        }
                    }
                    filesMigrationService.b++;
                    if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                        hl.d3(new tl3((Object) filesMigrationService, filesMigrationService.b, (byte) 8));
                        break;
                    }
                } else {
                    filesMigrationService.c(path.toFile(), file);
                    break;
                }
                break;
            case 2:
                h39 h39Var = (h39) obj3;
                m29 m29Var2 = (m29) obj2;
                Canvas canvas = (Canvas) obj;
                zy3 zy3Var = h39Var.y;
                RectF rectF = zy3Var.N;
                WeakHashMap weakHashMap = zy3Var.O;
                Paint paint = zy3Var.c;
                long currentTimeMillis = System.currentTimeMillis() - zy3.g0;
                while (i2 < m29Var2.getChildCount()) {
                    View childAt = m29Var2.getChildAt(i2);
                    if ((childAt instanceof l29) && childAt.getVisibility() == 0) {
                        if (weakHashMap.containsKey(childAt)) {
                            f = 10.0f;
                            f2 = 2.5f;
                        } else {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(hl.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) hl.O(2.5f))));
                        }
                        String key = ((l29) childAt).getKey();
                        if (key != null && (fArr = (float[]) zy3Var.n.get(key)) != null) {
                            float b2 = zy3.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                float width = childAt.getWidth();
                                float height = childAt.getHeight();
                                i = i2;
                                float O = (int) hl.O(f2);
                                m29Var = m29Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + width) - O, (translationY + height) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, hl.M(f), hl.M(f), paint);
                                }
                                i2 = i + 1;
                                m29Var2 = m29Var;
                            }
                        }
                    }
                    i = i2;
                    m29Var = m29Var2;
                    i2 = i + 1;
                    m29Var2 = m29Var;
                }
                if (!h39Var.d.J.isEmpty()) {
                    h39Var.y.invalidate();
                    break;
                }
                break;
            default:
                String str = (String) obj2;
                q03 q03Var = ((yda) obj3).b;
                k80 k80Var = new k80(new l80(((Integer) obj).intValue()));
                try {
                    q03.g.getClass();
                    q03.g(q03Var.b.b(str, "profiling-manager-info"), o03.a.R(k80Var));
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
