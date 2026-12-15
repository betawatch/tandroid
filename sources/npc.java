// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class npc {
    public final hj8 a;
    public lhb b;
    public String c;
    public boolean d;
    public ud1 e;
    public z58 f;
    public ArrayList g;
    public ihb h;
    public boolean i;
    public final xta j = new xta(this, (byte) 11);

    public npc(hj8 hj8Var) {
        this.a = hj8Var;
    }

    public final void a(int i, jhb jhbVar) {
        lhb lhbVar;
        jp3 jp3Var;
        jhb jhbVar2 = (jhbVar == null || DictationAsr.I(i)) ? jhbVar : null;
        String f = jhbVar2 == null ? null : jhbVar2.f();
        if (TextUtils.equals(f, this.c)) {
            return;
        }
        c();
        lhb lhbVar2 = this.b;
        if (lhbVar2 != null) {
            lhbVar2.c();
            this.b = null;
        }
        this.c = f;
        if (jhbVar2 != null) {
            lhb lhbVar3 = new lhb(jhbVar2, 0L, 0L, new alc(this, r9, (byte) 12));
            this.b = lhbVar3;
            lhb[] lhbVarArr = {lhbVar3};
            if (lhbVar3.f != null && ij7.e1().getBoolean("asr_video_captions", false) && (jp3Var = (lhbVar = this.b).f) != null && (DictationAsr.G((hp3) jp3Var.b) || DictationAsr.B((hp3) lhbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        lhb lhbVar;
        hj8 hj8Var = this.a;
        PhotoViewer photoViewer = hj8Var.a;
        if (this.d || (lhbVar = this.b) == null || lhbVar.f == null) {
            return;
        }
        this.d = true;
        z58 z58Var = this.f;
        if (z58Var == null) {
            z58 z58Var2 = new z58(photoViewer.f0.getContext(), (byte) 1);
            this.f = z58Var2;
            z58Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(bm.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(0);
            this.f.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            ql8 ql8Var = photoViewer.f0;
            z58 z58Var3 = this.f;
            am8 am8Var = photoViewer.i3;
            ql8Var.addView(z58Var3, am8Var != null ? ql8Var.indexOfChild(am8Var) : -1, x2f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (z58Var.getParent() == null) {
            ql8 ql8Var2 = photoViewer.f0;
            z58 z58Var4 = this.f;
            am8 am8Var2 = photoViewer.i3;
            ql8Var2.addView(z58Var4, am8Var2 != null ? ql8Var2.indexOfChild(am8Var2) : -1, x2f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        lhb lhbVar2 = this.b;
        lhbVar2.n = new v2c(hj8Var, (byte) 11);
        lhbVar2.d = 1;
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        float width = (((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : bm.q.x) - bm.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        lhbVar2.u = new rd1(textPaint, (byte) 1);
        lhbVar2.v = width * 0.96f;
        Context context = this.f.getContext();
        ql8 ql8Var3 = photoViewer.f0;
        rxb rxbVar = photoViewer.w2;
        jp3 jp3Var = lhbVar2.f;
        ud1 ud1Var = new ud1(context, ql8Var3, rxbVar, jp3Var == null ? "" : xp3.t(jp3Var.s()), new alc(this, lhbVar2, (byte) 13));
        this.e = ud1Var;
        lhbVar2.h(0L, 0L, new ym9(this, ud1Var, lhbVar2, (byte) 16));
        z58 z58Var5 = this.f;
        xta xtaVar = this.j;
        z58Var5.removeCallbacks(xtaVar);
        this.f.postOnAnimation(xtaVar);
    }

    public final void c() {
        lhb lhbVar = this.b;
        if (lhbVar != null) {
            lhbVar.i();
        }
        ud1 ud1Var = this.e;
        if (ud1Var != null) {
            ud1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        z58 z58Var = this.f;
        if (z58Var != null) {
            z58Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        lhb lhbVar = this.b;
        if (lhbVar == null || lhbVar.f == null) {
            return;
        }
        if (this.d) {
            ij7.e1().edit().putBoolean("asr_video_captions", false).apply();
            c();
        } else {
            ij7.e1().edit().putBoolean("asr_video_captions", true).apply();
            b();
        }
        this.a.a();
    }
}
