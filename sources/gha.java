// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gha implements gn9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ pia e;

    public gha(pia piaVar, int i, Context context, bqd bqdVar, Integer num) {
        this.e = piaVar;
        this.a = i;
        this.b = context;
        this.c = bqdVar;
        this.d = num;
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, View view) {
        pia piaVar = this.e;
        int i2 = piaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && piaVar.l1 && (view instanceof zha)) {
            if (i3 == 1 || i3 == 8) {
                piaVar.j();
                try {
                    piaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                zha zhaVar = (zha) view;
                if (!zhaVar.r && !aee.h(i2).p()) {
                    ao aoVar = zhaVar.e;
                    TLRPC.Document document = aoVar.document;
                    if (document == null) {
                        document = pn.e(i2, aoVar.documentId);
                    }
                    piaVar.n(zhaVar, Long.valueOf(zhaVar.e.documentId), document, zhaVar.s, null);
                    return true;
                }
                piaVar.W0 = zhaVar;
                piaVar.Y0 = 0.0f;
                piaVar.X0 = false;
                if (zhaVar.r) {
                    piaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i2).r.get(piaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        piaVar.Z0.Y(mz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", piaVar.W0.x, 0);
                    }
                } else {
                    piaVar.setBigReactionAnimatedEmoji(new pn(4, i2, piaVar.W0.e.documentId));
                }
                piaVar.l0.invalidate();
                piaVar.k();
                return true;
            }
            zha zhaVar2 = (zha) view;
            if (zhaVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = zhaVar2.s;
                fha fhaVar = new fha(this, this.b, piaVar.Y1, piaVar, zhaVar2, this.c, view, tL_starGiftUnique);
                piaVar.b1 = fhaVar;
                fhaVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // gn9
    public final void g() {
        pia piaVar = this.e;
        if (piaVar.W0 != null) {
            piaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(piaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new gfa(this, (byte) 1));
            ofFloat.addListener(new f49((Object) this, (byte) 18));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(c93.f);
            ofFloat.start();
        }
    }

    @Override // gn9
    public final void j(float f) {
    }
}
