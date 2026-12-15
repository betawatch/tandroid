// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c9a implements vf9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ayb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ naa e;

    public c9a(naa naaVar, int i, Context context, ayb aybVar, Integer num) {
        this.e = naaVar;
        this.a = i;
        this.b = context;
        this.c = aybVar;
        this.d = num;
    }

    @Override // vf9
    public final void e() {
        naa naaVar = this.e;
        if (naaVar.T0 != null) {
            naaVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(naaVar.V0, 0.0f);
            ofFloat.addUpdateListener(new f29(this, (byte) 28));
            ofFloat.addListener(new a19((Object) this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
        }
    }

    @Override // vf9
    public final boolean g(float f, float f2, int i, View view) {
        naa naaVar = this.e;
        int i2 = naaVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && naaVar.i1 && (view instanceof v9a)) {
            if (i3 == 1 || i3 == 8) {
                naaVar.k();
                try {
                    naaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                v9a v9aVar = (v9a) view;
                if (!v9aVar.s && !glc.h(i2).p()) {
                    bn bnVar = v9aVar.e;
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        document = qm.e(i2, bnVar.documentId);
                    }
                    naaVar.o(v9aVar, Long.valueOf(v9aVar.e.documentId), document, v9aVar.w, null);
                    return true;
                }
                naaVar.T0 = v9aVar;
                naaVar.V0 = 0.0f;
                naaVar.U0 = false;
                if (v9aVar.s) {
                    naaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(i2).r.get(naaVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        naaVar.W0.Z(tt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", naaVar.T0.y, 0);
                    }
                } else {
                    naaVar.setBigReactionAnimatedEmoji(new qm(4, i2, naaVar.T0.e.documentId));
                }
                naaVar.i0.invalidate();
                naaVar.l();
                return true;
            }
            v9a v9aVar2 = (v9a) view;
            if (v9aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = v9aVar2.w;
                b9a b9aVar = new b9a(this, this.b, naaVar.V1, naaVar, v9aVar2, this.c, view, tL_starGiftUnique);
                naaVar.Y0 = b9aVar;
                b9aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // vf9
    public final void h(float f) {
    }
}
