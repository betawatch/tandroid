// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oia implements lo9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ h8c c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ xja e;

    public oia(xja xjaVar, int i, Context context, h8c h8cVar, Integer num) {
        this.e = xjaVar;
        this.a = i;
        this.b = context;
        this.c = h8cVar;
        this.d = num;
    }

    @Override // lo9
    public final void e() {
        xja xjaVar = this.e;
        if (xjaVar.W0 != null) {
            xjaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(xjaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new mia(this, (byte) 0));
            ofFloat.addListener(new j59((Object) this, (byte) 17));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(m93.f);
            ofFloat.start();
        }
    }

    @Override // lo9
    public final boolean f(float f, float f2, int i, View view) {
        xja xjaVar = this.e;
        int i2 = xjaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && xjaVar.l1 && (view instanceof hja)) {
            if (i3 == 1 || i3 == 8) {
                xjaVar.j();
                try {
                    xjaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                hja hjaVar = (hja) view;
                if (!hjaVar.r && !hwc.h(i2).p()) {
                    co coVar = hjaVar.e;
                    TLRPC.Document document = coVar.document;
                    if (document == null) {
                        document = rn.e(i2, coVar.documentId);
                    }
                    xjaVar.n(hjaVar, Long.valueOf(hjaVar.e.documentId), document, hjaVar.s, null);
                    return true;
                }
                xjaVar.W0 = hjaVar;
                xjaVar.Y0 = 0.0f;
                xjaVar.X0 = false;
                if (hjaVar.r) {
                    xjaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i2).r.get(xjaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        xjaVar.Z0.Y(xz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", xjaVar.W0.x, 0);
                    }
                } else {
                    xjaVar.setBigReactionAnimatedEmoji(new rn(4, i2, xjaVar.W0.e.documentId));
                }
                xjaVar.l0.invalidate();
                xjaVar.k();
                return true;
            }
            hja hjaVar2 = (hja) view;
            if (hjaVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = hjaVar2.s;
                nia niaVar = new nia(this, this.b, xjaVar.Y1, xjaVar, hjaVar2, this.c, view, tL_starGiftUnique);
                xjaVar.b1 = niaVar;
                niaVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // lo9
    public final void j(float f) {
    }
}
