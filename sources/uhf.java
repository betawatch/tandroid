// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uhf extends FrameLayout implements xue {
    public final ave a;
    public final vf0 b;
    public final xg0 c;
    public final nka d;
    public final ImageView e;
    public final md0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public uhf(Context context, ave aveVar) {
        super(context);
        this.r = yhf.w0;
        this.x = true;
        this.a = aveVar;
        this.s = eve.u0(eve.s6, aveVar);
        this.w = eve.u0(eve.h6, aveVar);
        this.f = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(24.0f));
        boolean z = md6.a0;
        addView(vf0Var, f2i.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        xg0 xg0Var = new xg0(context, (byte) 6);
        this.c = xg0Var;
        jq7.i(xg0Var);
        fwe.W(xg0Var, eve.A6, aveVar);
        xg0Var.setTextSize(17);
        xg0Var.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z2 = md6.a0;
        addView(xg0Var, f2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.d = nkaVar;
        nkaVar.setTextSize(14);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z3 = md6.a0;
        addView(nkaVar, f2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.g6, aveVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = md6.a0;
        addView(imageView, f2i.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        jlb jlbVar;
        w8d w8dVar;
        x9d x9dVar;
        vf0 vf0Var = this.b;
        nka nkaVar = this.d;
        xg0 xg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            xg0Var.k("");
            nkaVar.l("", false);
            vf0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof w8d) {
            w8dVar = (w8d) tLObject;
            jlbVar = null;
        } else if (tLObject instanceof jlb) {
            jlbVar = (jlb) tLObject;
            w8dVar = null;
        } else {
            jlbVar = null;
            w8dVar = null;
        }
        md0 md0Var = this.f;
        if (w8dVar != null) {
            md0Var.p(w8dVar);
        } else if (jlbVar != null) {
            md0Var.o(jlbVar);
        } else {
            md0Var.j(this.n, "#", null, null);
        }
        xg0Var.k(w8dVar != null ? hif.r(w8dVar) : jlbVar.title);
        if (this.h != null) {
            nkaVar.setTextColor(this.s);
            nkaVar.l(this.h, false);
            if (vf0Var != null) {
                vf0Var.h(w8dVar, md0Var);
            }
        } else if (w8dVar != null) {
            if (w8dVar.bot) {
                nkaVar.setTextColor(this.s);
                if (w8dVar.bot_chat_history) {
                    nkaVar.l(md6.M0(2131752889, null), false);
                } else {
                    nkaVar.l(md6.M0(2131752890, null), false);
                }
            } else {
                long j = w8dVar.id;
                int i = this.r;
                if (j == yhf.h(i).e() || (((x9dVar = w8dVar.status) != null && x9dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || rd7.w1(i).f0.containsKey(Long.valueOf(w8dVar.id)))) {
                    nkaVar.setTextColor(this.w);
                    nkaVar.l(md6.M0(2131747358, null), false);
                } else {
                    nkaVar.setTextColor(this.s);
                    nkaVar.l(md6.d0(i, w8dVar, null, null), false);
                }
            }
            vf0Var.h(w8dVar, md0Var);
        } else if (jlbVar != null) {
            nkaVar.setTextColor(this.s);
            if (!lc2.T(jlbVar) || jlbVar.megagroup) {
                int i2 = jlbVar.participants_count;
                if (i2 != 0) {
                    nkaVar.l(md6.G(i2, "Members", new Object[0]), false);
                } else if (jlbVar.has_geo) {
                    nkaVar.l(md6.M0(2131748248, null), false);
                } else if (lc2.t0(jlbVar)) {
                    nkaVar.l(md6.M0(2131748244, null), false);
                } else {
                    nkaVar.l(md6.M0(2131748247, null), false);
                }
            } else {
                int i3 = jlbVar.participants_count;
                if (i3 != 0) {
                    nkaVar.l(md6.G(i3, "Subscribers", new Object[0]), false);
                } else if (lc2.t0(jlbVar)) {
                    nkaVar.l(md6.M0(2131752247, null), false);
                } else {
                    nkaVar.l(md6.M0(2131752258, null), false);
                }
            }
            vf0Var.h(jlbVar, md0Var);
        } else {
            vf0Var.setImageDrawable(md0Var);
        }
        vf0Var.setRoundRadius(pm.M((jlbVar == null || !jlbVar.forum) ? 24.0f : 14.0f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() != 0) {
            imageView.getVisibility();
        } else {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // xue
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            ave aveVar = this.a;
            if (this.x) {
                this.s = eve.u0(eve.s6, aveVar);
                this.w = eve.u0(eve.h6, aveVar);
            }
            nka nkaVar = this.d;
            if (nkaVar != null) {
                int textColor = nkaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    nkaVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    nkaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
