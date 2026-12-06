// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw1 implements ResultCallback, td {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ aw1(ew1 ew1Var, m14 m14Var, boolean z, em7 em7Var, int i) {
        this.c = ew1Var;
        this.d = m14Var;
        this.b = z;
        this.e = em7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ew1 ew1Var = (ew1) this.c;
        m14 m14Var = (m14) this.d;
        em7 em7Var = (em7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((j3d) pair.second).a;
            m14 m14Var2 = ew1Var.f;
            if (m14Var2 == null || longValue != m14Var2.h(ew1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = ew1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = m14Var.j(this.b ? 1 : 0).settings.intensity;
            em7Var.J = ((j3d) pair.second).b;
            em7Var.h();
            long j = ew1Var.G.qb;
            if (em7Var.J != null) {
                em7Var.K = new Random(j).nextInt(em7Var.J.size());
                em7Var.h();
            }
            em7Var.u(i, bitmap);
            em7Var.v(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ew1Var.i = ofFloat;
            ofFloat.addUpdateListener(new zv1(em7Var, (byte) 2));
            ew1Var.i.setDuration(250L);
            ew1Var.i.start();
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        ua4 ua4Var = (ua4) this.c;
        qa4 qa4Var = (qa4) this.d;
        k97 k97Var = (k97) this.e;
        if (qa4Var.getText().toString().length() > this.a) {
            ul.B3(qa4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {qa4Var.getText()};
        tL_textWithEntities.entities = yw6.d0(ua4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ua4Var.a(k97Var, tL_textWithEntities, this.b);
        wdVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ aw1(ua4 ua4Var, qa4 qa4Var, int i, k97 k97Var, boolean z) {
        this.c = ua4Var;
        this.d = qa4Var;
        this.a = i;
        this.e = k97Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
