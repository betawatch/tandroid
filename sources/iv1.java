// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.List;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv1 implements ResultCallback, ed {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iv1(mv1 mv1Var, m04 m04Var, boolean z, tk7 tk7Var, int i) {
        this.c = mv1Var;
        this.d = m04Var;
        this.b = z;
        this.e = tk7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        mv1 mv1Var = (mv1) this.c;
        m04 m04Var = (m04) this.d;
        tk7 tk7Var = (tk7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((r0d) pair.second).a;
            m04 m04Var2 = mv1Var.f;
            if (m04Var2 == null || longValue != m04Var2.h(mv1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = mv1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = m04Var.j(this.b ? 1 : 0).settings.intensity;
            List list = ((r0d) pair.second).b;
            tk7Var.R = list;
            long j = mv1Var.G.qb;
            if (list != null) {
                tk7Var.S = new Random(j).nextInt(tk7Var.R.size());
            }
            tk7Var.r(i, bitmap);
            tk7Var.s(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            mv1Var.i = ofFloat;
            ofFloat.addUpdateListener(new hv1(tk7Var, (byte) 2));
            mv1Var.i.setDuration(250L);
            mv1Var.i.start();
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        w94 w94Var = (w94) this.c;
        s94 s94Var = (s94) this.d;
        z77 z77Var = (z77) this.e;
        if (s94Var.getText().toString().length() > this.a) {
            gl.A3(s94Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {s94Var.getText()};
        tL_textWithEntities.entities = nv6.d0(w94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        w94Var.a(z77Var, tL_textWithEntities, this.b);
        hdVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ iv1(w94 w94Var, s94 s94Var, int i, z77 z77Var, boolean z) {
        this.c = w94Var;
        this.d = s94Var;
        this.a = i;
        this.e = z77Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
