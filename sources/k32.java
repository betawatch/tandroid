// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k32 implements bta, cta, fy4, fx4, nd, zjc, e93, ekc, ls2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ k32(byte b) {
        this.a = b;
    }

    public static tl2 a() {
        InputStream open = a.b.getAssets().open("grammars.dat");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[TLObject.FLAG_13];
                while (true) {
                    int read = open.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        open.close();
                        return new tl2(new PrismaHighlighter(byteArray));
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static /* synthetic */ void b(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // fx4
    public final boolean c(ws6 ws6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(ws6Var);
        }
    }

    @Override // e93
    public final g93 createDataSource() {
        return new xx(a.b);
    }

    @Override // cta
    public final void d(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((l32) obj).setLoadProgress(f);
                break;
            case 3:
                ((q32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                em2 em2Var = (em2) obj;
                em2Var.N1 = f;
                if (em2Var.getParent() != null) {
                    ((View) em2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                em2 em2Var2 = (em2) obj;
                em2Var2.O1 = f;
                if (em2Var2.getParent() != null) {
                    ((View) em2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                em2 em2Var3 = (em2) obj;
                em2Var3.P1 = f;
                if (em2Var3.getParent() != null) {
                    ((View) em2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                em2 em2Var4 = (em2) obj;
                em2Var4.Q1 = f;
                if (em2Var4.getParent() != null) {
                    ((View) em2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // ls2
    public final List f(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // zjc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? ag6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // bta
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((l32) obj).c;
            case 2:
                return ((q32) obj).getSwipeOffsetY();
            case 17:
                return ((em2) obj).N1;
            case 19:
                return ((em2) obj).O1;
            case 21:
                return ((em2) obj).P1;
            default:
                return ((em2) obj).Q1;
        }
    }

    @Override // fy4
    public final Object m(Object obj) {
        switch (this.a) {
            case 4:
                dta dtaVar = q32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 6:
                qdVar.dismiss();
                break;
            default:
                qdVar.dismiss();
                break;
        }
    }
}
