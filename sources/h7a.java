// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h7a implements td9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ nvb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ r8a e;

    public h7a(r8a r8aVar, int i, Context context, nvb nvbVar, Integer num) {
        this.e = r8aVar;
        this.a = i;
        this.b = context;
        this.c = nvbVar;
        this.d = num;
    }

    @Override // td9
    public final boolean c(float f, float f2, int i, View view) {
        r8a r8aVar = this.e;
        int i2 = r8aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && r8aVar.i1 && (view instanceof a8a)) {
            if (i3 == 1 || i3 == 8) {
                r8aVar.k();
                try {
                    r8aVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                a8a a8aVar = (a8a) view;
                if (!a8aVar.s && !uic.h(i2).p()) {
                    um umVar = a8aVar.e;
                    TLRPC.Document document = umVar.document;
                    if (document == null) {
                        document = jm.e(i2, umVar.documentId);
                    }
                    r8aVar.o(a8aVar, Long.valueOf(a8aVar.e.documentId), document, a8aVar.w, null);
                    return true;
                }
                r8aVar.T0 = a8aVar;
                r8aVar.V0 = 0.0f;
                r8aVar.U0 = false;
                if (a8aVar.s) {
                    r8aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i2).r.get(r8aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        r8aVar.W0.Z(sr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", r8aVar.T0.y, 0);
                    }
                } else {
                    r8aVar.setBigReactionAnimatedEmoji(new jm(4, i2, r8aVar.T0.e.documentId));
                }
                r8aVar.i0.invalidate();
                r8aVar.l();
                return true;
            }
            a8a a8aVar2 = (a8a) view;
            if (a8aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = a8aVar2.w;
                g7a g7aVar = new g7a(this, this.b, r8aVar.V1, r8aVar, a8aVar2, this.c, view, tL_starGiftUnique);
                r8aVar.Y0 = g7aVar;
                g7aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // td9
    public final void j() {
        r8a r8aVar = this.e;
        if (r8aVar.T0 != null) {
            r8aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(r8aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new n49(this, (byte) 25));
            ofFloat.addListener(new g59((Object) this, (byte) 12));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(n63.f);
            ofFloat.start();
        }
    }

    @Override // td9
    public final void o(float f) {
    }
}
