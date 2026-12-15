// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw1 implements ResultCallback, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ aw1(ew1 ew1Var, f24 f24Var, boolean z, ao7 ao7Var, int i) {
        this.c = ew1Var;
        this.d = f24Var;
        this.b = z;
        this.e = ao7Var;
        this.a = i;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ob4 ob4Var = (ob4) this.c;
        kb4 kb4Var = (kb4) this.d;
        db7 db7Var = (db7) this.e;
        if (kb4Var.getText().toString().length() > this.a) {
            bm.C3(kb4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {kb4Var.getText()};
        tL_textWithEntities.entities = sy6.d0(ob4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ob4Var.a(db7Var, tL_textWithEntities, this.b);
        deVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ew1 ew1Var = (ew1) this.c;
        f24 f24Var = (f24) this.d;
        ao7 ao7Var = (ao7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((b6d) pair.second).a;
            f24 f24Var2 = ew1Var.f;
            if (f24Var2 == null || longValue != f24Var2.h(ew1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = ew1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = f24Var.j(this.b ? 1 : 0).settings.intensity;
            ao7Var.J = ((b6d) pair.second).b;
            ao7Var.i();
            long j = ew1Var.z.tb;
            if (ao7Var.J != null) {
                ao7Var.K = new Random(j).nextInt(ao7Var.J.size());
                ao7Var.i();
            }
            ao7Var.v(i, bitmap);
            ao7Var.w(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ew1Var.i = ofFloat;
            ofFloat.addUpdateListener(new zv1(ao7Var, (byte) 2));
            ew1Var.i.setDuration(250L);
            ew1Var.i.start();
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ aw1(ob4 ob4Var, kb4 kb4Var, int i, db7 db7Var, boolean z) {
        this.c = ob4Var;
        this.d = kb4Var;
        this.a = i;
        this.e = db7Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
