// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b9a implements uf9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ yxb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ maa e;

    public b9a(maa maaVar, int i, Context context, yxb yxbVar, Integer num) {
        this.e = maaVar;
        this.a = i;
        this.b = context;
        this.c = yxbVar;
        this.d = num;
    }

    @Override // uf9
    public final void e() {
        maa maaVar = this.e;
        if (maaVar.T0 != null) {
            maaVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(maaVar.V0, 0.0f);
            ofFloat.addUpdateListener(new e29(this, (byte) 28));
            ofFloat.addListener(new z09((Object) this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
        }
    }

    @Override // uf9
    public final boolean g(float f, float f2, int i, View view) {
        maa maaVar = this.e;
        int i2 = maaVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && maaVar.i1 && (view instanceof u9a)) {
            if (i3 == 1 || i3 == 8) {
                maaVar.k();
                try {
                    maaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                u9a u9aVar = (u9a) view;
                if (!u9aVar.s && !dlc.h(i2).p()) {
                    bn bnVar = u9aVar.e;
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        document = qm.e(i2, bnVar.documentId);
                    }
                    maaVar.o(u9aVar, Long.valueOf(u9aVar.e.documentId), document, u9aVar.w, null);
                    return true;
                }
                maaVar.T0 = u9aVar;
                maaVar.V0 = 0.0f;
                maaVar.U0 = false;
                if (u9aVar.s) {
                    maaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i2).r.get(maaVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        maaVar.W0.Z(st5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", maaVar.T0.y, 0);
                    }
                } else {
                    maaVar.setBigReactionAnimatedEmoji(new qm(4, i2, maaVar.T0.e.documentId));
                }
                maaVar.i0.invalidate();
                maaVar.l();
                return true;
            }
            u9a u9aVar2 = (u9a) view;
            if (u9aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = u9aVar2.w;
                a9a a9aVar = new a9a(this, this.b, maaVar.V1, maaVar, u9aVar2, this.c, view, tL_starGiftUnique);
                maaVar.Y0 = a9aVar;
                a9aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // uf9
    public final void h(float f) {
    }
}
