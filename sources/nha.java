// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nha implements ln9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ xia e;

    public nha(xia xiaVar, int i, Context context, z6c z6cVar, Integer num) {
        this.e = xiaVar;
        this.a = i;
        this.b = context;
        this.c = z6cVar;
        this.d = num;
    }

    @Override // ln9
    public final void e() {
        xia xiaVar = this.e;
        if (xiaVar.W0 != null) {
            xiaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(xiaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new nfa(this, (byte) 1));
            ofFloat.addListener(new k49((Object) this, (byte) 17));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(k93.f);
            ofFloat.start();
        }
    }

    @Override // ln9
    public final boolean f(float f, float f2, int i, View view) {
        xia xiaVar = this.e;
        int i2 = xiaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && xiaVar.l1 && (view instanceof gia)) {
            if (i3 == 1 || i3 == 8) {
                xiaVar.j();
                try {
                    xiaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                gia giaVar = (gia) view;
                if (!giaVar.r && !yuc.h(i2).p()) {
                    co coVar = giaVar.e;
                    TLRPC.Document document = coVar.document;
                    if (document == null) {
                        document = rn.e(i2, coVar.documentId);
                    }
                    xiaVar.n(giaVar, Long.valueOf(giaVar.e.documentId), document, giaVar.s, null);
                    return true;
                }
                xiaVar.W0 = giaVar;
                xiaVar.Y0 = 0.0f;
                xiaVar.X0 = false;
                if (giaVar.r) {
                    xiaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i2).r.get(xiaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        xiaVar.Z0.Y(tz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", xiaVar.W0.x, 0);
                    }
                } else {
                    xiaVar.setBigReactionAnimatedEmoji(new rn(4, i2, xiaVar.W0.e.documentId));
                }
                xiaVar.l0.invalidate();
                xiaVar.k();
                return true;
            }
            gia giaVar2 = (gia) view;
            if (giaVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = giaVar2.s;
                mha mhaVar = new mha(this, this.b, xiaVar.Y1, xiaVar, giaVar2, this.c, view, tL_starGiftUnique);
                xiaVar.b1 = mhaVar;
                mhaVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // ln9
    public final void j(float f) {
    }
}
