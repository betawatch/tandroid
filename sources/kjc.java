// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kjc {
    public final be8 a;
    public nbb b;
    public String c;
    public boolean d;
    public jc1 e;
    public s08 f;
    public ArrayList g;
    public kbb h;
    public boolean i;
    public final mqa j = new mqa(this, (byte) 11);

    public kjc(be8 be8Var) {
        this.a = be8Var;
    }

    public final void a(int i, lbb lbbVar) {
        nbb nbbVar;
        cn3 cn3Var;
        lbb lbbVar2 = (lbbVar == null || (DictationAsr.x(i) && do3.h())) ? lbbVar : null;
        String g = lbbVar2 == null ? null : lbbVar2.g();
        if (TextUtils.equals(g, this.c)) {
            return;
        }
        c();
        nbb nbbVar2 = this.b;
        if (nbbVar2 != null) {
            nbbVar2.c();
            this.b = null;
        }
        this.c = g;
        if (lbbVar2 != null) {
            nbb nbbVar3 = new nbb(lbbVar2, 0L, 0L, new sac(this, r9, (byte) 20));
            this.b = nbbVar3;
            nbb[] nbbVarArr = {nbbVar3};
            if (nbbVar3.f != null && ef7.e1().getBoolean("asr_video_captions", false) && (cn3Var = (nbbVar = this.b).f) != null && (DictationAsr.B((an3) cn3Var.b) || DictationAsr.z((an3) nbbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        nbb nbbVar;
        be8 be8Var = this.a;
        PhotoViewer photoViewer = be8Var.a;
        if (this.d || (nbbVar = this.b) == null || nbbVar.f == null) {
            return;
        }
        this.d = true;
        s08 s08Var = this.f;
        if (s08Var == null) {
            s08 s08Var2 = new s08(photoViewer.f0.getContext(), (byte) 1);
            this.f = s08Var2;
            s08Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(hl.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(0);
            this.f.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            ig8 ig8Var = photoViewer.f0;
            s08 s08Var3 = this.f;
            sg8 sg8Var = photoViewer.i3;
            ig8Var.addView(s08Var3, sg8Var != null ? ig8Var.indexOfChild(sg8Var) : -1, rwe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (s08Var.getParent() == null) {
            ig8 ig8Var2 = photoViewer.f0;
            s08 s08Var4 = this.f;
            sg8 sg8Var2 = photoViewer.i3;
            ig8Var2.addView(s08Var4, sg8Var2 != null ? ig8Var2.indexOfChild(sg8Var2) : -1, rwe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        nbb nbbVar2 = this.b;
        nbbVar2.n = new dxb(be8Var, (byte) 10);
        nbbVar2.d = 1;
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        float width = (((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : hl.q.x) - hl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        nbbVar2.u = new gc1(textPaint, (byte) 1);
        nbbVar2.v = width * 0.96f;
        Context context = this.f.getContext();
        ig8 ig8Var3 = photoViewer.f0;
        trb trbVar = photoViewer.w2;
        cn3 cn3Var = nbbVar2.f;
        jc1 jc1Var = new jc1(context, ig8Var3, trbVar, cn3Var == null ? "" : on3.t(cn3Var.t()), new sac(this, nbbVar2, (byte) 21));
        this.e = jc1Var;
        nbbVar2.h(0L, 0L, new er9(this, jc1Var, nbbVar2));
        s08 s08Var5 = this.f;
        mqa mqaVar = this.j;
        s08Var5.removeCallbacks(mqaVar);
        this.f.postOnAnimation(mqaVar);
    }

    public final void c() {
        nbb nbbVar = this.b;
        if (nbbVar != null) {
            nbbVar.i();
        }
        jc1 jc1Var = this.e;
        if (jc1Var != null) {
            jc1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        s08 s08Var = this.f;
        if (s08Var != null) {
            s08Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        nbb nbbVar = this.b;
        if (nbbVar == null || nbbVar.f == null) {
            return;
        }
        if (this.d) {
            ef7.e1().edit().putBoolean("asr_video_captions", false).apply();
            c();
        } else {
            ef7.e1().edit().putBoolean("asr_video_captions", true).apply();
            b();
        }
        this.a.a();
    }
}
