// default package

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o0b extends ImageReceiver {
    public final /* synthetic */ byte Q1 = 0;
    public final /* synthetic */ Object R1;
    public final /* synthetic */ Object S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0b(p0b p0bVar, ave aveVar) {
        super(null);
        this.S1 = p0bVar;
        this.R1 = aveVar;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        byte b = this.Q1;
        Object obj = this.S1;
        Object obj2 = this.R1;
        switch (b) {
            case 0:
                ave aveVar = (ave) obj2;
                p0b p0bVar = (p0b) obj;
                ImageView imageView = p0bVar.N;
                if ((drawable instanceof BitmapDrawable) && p0bVar.O == 0) {
                    int K0 = pm.K0(((BitmapDrawable) drawable).getBitmap());
                    p0bVar.O = K0;
                    if (K0 == -1 || K0 == 0) {
                        int i3 = eve.k5;
                        p0bVar.O = eve.u0(i3, aveVar);
                        fwe.B(imageView, eve.Z(pm.M(12.0f), p0bVar.O), fwe.M(i3), aveVar);
                    } else {
                        imageView.setBackground(eve.Z(pm.M(12.0f), p0bVar.O));
                    }
                    invalidate();
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    pm.r(runnable);
                    ((l3b) ((qw0) obj).d).run();
                }
                pm.h3(new kqa(this, (byte) 22));
                return f0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0b(Runnable[] runnableArr, qw0 qw0Var) {
        super(null);
        this.R1 = runnableArr;
        this.S1 = qw0Var;
    }
}
