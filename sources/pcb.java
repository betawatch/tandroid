// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pcb extends ImageReceiver {
    public final /* synthetic */ byte Q1 = 0;
    public final /* synthetic */ Object R1;
    public final /* synthetic */ Object S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcb(qcb qcbVar, ule uleVar) {
        super(null);
        this.S1 = qcbVar;
        this.R1 = uleVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        byte b = this.Q1;
        Object obj = this.S1;
        Object obj2 = this.R1;
        switch (b) {
            case 0:
                ule uleVar = (ule) obj2;
                qcb qcbVar = (qcb) obj;
                ImageView imageView = qcbVar.N;
                if ((drawable instanceof BitmapDrawable) && qcbVar.O == 0) {
                    int K0 = nm.K0(((BitmapDrawable) drawable).getBitmap());
                    qcbVar.O = K0;
                    if (K0 == -1 || K0 == 0) {
                        int i3 = yle.k5;
                        qcbVar.O = yle.u0(i3, uleVar);
                        ane.B(imageView, yle.Z(nm.M(12.0f), qcbVar.O), ane.M(i3), uleVar);
                    } else {
                        imageView.setBackground(yle.Z(nm.M(12.0f), qcbVar.O));
                    }
                    invalidate();
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    nm.r(runnable);
                    ((ufb) ((fx0) obj).d).run();
                }
                nm.h3(new qwa((Object) this, (byte) 26));
                return f0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcb(Runnable[] runnableArr, fx0 fx0Var) {
        super(null);
        this.R1 = runnableArr;
        this.S1 = fx0Var;
    }
}
