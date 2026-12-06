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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p32 implements ota, pta, ly4, kx4, td, gkc, j93, lkc, ps2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ p32(byte b) {
        this.a = b;
    }

    public static yl2 a() {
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
                        return new yl2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void g(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // pta
    public final void c(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((q32) obj).setLoadProgress(f);
                break;
            case 3:
                ((v32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                jm2 jm2Var = (jm2) obj;
                jm2Var.N1 = f;
                if (jm2Var.getParent() != null) {
                    ((View) jm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                jm2 jm2Var2 = (jm2) obj;
                jm2Var2.O1 = f;
                if (jm2Var2.getParent() != null) {
                    ((View) jm2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                jm2 jm2Var3 = (jm2) obj;
                jm2Var3.P1 = f;
                if (jm2Var3.getParent() != null) {
                    ((View) jm2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                jm2 jm2Var4 = (jm2) obj;
                jm2Var4.Q1 = f;
                if (jm2Var4.getParent() != null) {
                    ((View) jm2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // j93
    public final l93 createDataSource() {
        return new dy(a.b);
    }

    @Override // kx4
    public final boolean d(ct6 ct6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(ct6Var);
        }
    }

    @Override // ps2
    public final List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // gkc
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? fg6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // ota
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((q32) obj).c;
            case 2:
                return ((v32) obj).getSwipeOffsetY();
            case 17:
                return ((jm2) obj).N1;
            case 19:
                return ((jm2) obj).O1;
            case 21:
                return ((jm2) obj).P1;
            default:
                return ((jm2) obj).Q1;
        }
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // ly4
    public final Object l(Object obj) {
        switch (this.a) {
            case 4:
                qta qtaVar = v32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 6:
                wdVar.dismiss();
                break;
            default:
                wdVar.dismiss();
                break;
        }
    }
}
