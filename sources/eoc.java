// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eoc {
    public final pi8 a;
    public egb b;
    public String c;
    public boolean d;
    public rd1 e;
    public j58 f;
    public ArrayList g;
    public bgb h;
    public boolean i;
    public final fsa j = new fsa(this, (byte) 12);

    public eoc(pi8 pi8Var) {
        this.a = pi8Var;
    }

    public final void a(int i, cgb cgbVar) {
        egb egbVar;
        xo3 xo3Var;
        cgb cgbVar2 = (cgbVar == null || DictationAsr.H(i)) ? cgbVar : null;
        String c = cgbVar2 == null ? null : cgbVar2.c();
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        c();
        egb egbVar2 = this.b;
        if (egbVar2 != null) {
            egbVar2.c();
            this.b = null;
        }
        this.c = c;
        if (cgbVar2 != null) {
            egb egbVar3 = new egb(cgbVar2, 0L, 0L, new rjc(this, r9, (byte) 12));
            this.b = egbVar3;
            egb[] egbVarArr = {egbVar3};
            if (egbVar3.f != null && xi7.e1().getBoolean("asr_video_captions", false) && (xo3Var = (egbVar = this.b).f) != null && (DictationAsr.F((vo3) xo3Var.b) || DictationAsr.B((vo3) egbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        egb egbVar;
        pi8 pi8Var = this.a;
        PhotoViewer photoViewer = pi8Var.a;
        if (this.d || (egbVar = this.b) == null || egbVar.f == null) {
            return;
        }
        this.d = true;
        j58 j58Var = this.f;
        if (j58Var == null) {
            j58 j58Var2 = new j58(photoViewer.f0.getContext(), (byte) 1);
            this.f = j58Var2;
            j58Var2.setEnabled(false);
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
            zk8 zk8Var = photoViewer.f0;
            j58 j58Var3 = this.f;
            jl8 jl8Var = photoViewer.i3;
            zk8Var.addView(j58Var3, jl8Var != null ? zk8Var.indexOfChild(jl8Var) : -1, k1f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (j58Var.getParent() == null) {
            zk8 zk8Var2 = photoViewer.f0;
            j58 j58Var4 = this.f;
            jl8 jl8Var2 = photoViewer.i3;
            zk8Var2.addView(j58Var4, jl8Var2 != null ? zk8Var2.indexOfChild(jl8Var2) : -1, k1f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        egb egbVar2 = this.b;
        egbVar2.n = new j1c(pi8Var, (byte) 11);
        egbVar2.d = 1;
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        float width = (((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : bm.q.x) - bm.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        egbVar2.u = new od1(textPaint, (byte) 1);
        egbVar2.v = width * 0.96f;
        Context context = this.f.getContext();
        zk8 zk8Var3 = photoViewer.f0;
        iwb iwbVar = photoViewer.w2;
        xo3 xo3Var = egbVar2.f;
        rd1 rd1Var = new rd1(context, zk8Var3, iwbVar, xo3Var == null ? "" : lp3.t(xo3Var.t()), new rjc(this, egbVar2, (byte) 13));
        this.e = rd1Var;
        egbVar2.h(0L, 0L, new kv9(this, rd1Var, egbVar2));
        j58 j58Var5 = this.f;
        fsa fsaVar = this.j;
        j58Var5.removeCallbacks(fsaVar);
        this.f.postOnAnimation(fsaVar);
    }

    public final void c() {
        egb egbVar = this.b;
        if (egbVar != null) {
            egbVar.i();
        }
        rd1 rd1Var = this.e;
        if (rd1Var != null) {
            rd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        j58 j58Var = this.f;
        if (j58Var != null) {
            j58Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        egb egbVar = this.b;
        if (egbVar == null || egbVar.f == null) {
            return;
        }
        if (this.d) {
            xi7.e1().edit().putBoolean("asr_video_captions", false).apply();
            c();
        } else {
            xi7.e1().edit().putBoolean("asr_video_captions", true).apply();
            b();
        }
        this.a.a();
    }
}
