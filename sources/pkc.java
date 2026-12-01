// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pkc {
    public final ff8 a;
    public rcb b;
    public String c;
    public boolean d;
    public uc1 e;
    public w18 f;
    public ArrayList g;
    public ocb h;
    public boolean i;
    public final zoa j = new zoa(this, (byte) 13);

    public pkc(ff8 ff8Var) {
        this.a = ff8Var;
    }

    public final void a(int i, pcb pcbVar) {
        rcb rcbVar;
        vn3 vn3Var;
        pcb pcbVar2 = (pcbVar == null || (DictationAsr.x(i) && xo3.h())) ? pcbVar : null;
        String o = pcbVar2 == null ? null : pcbVar2.o();
        if (TextUtils.equals(o, this.c)) {
            return;
        }
        c();
        rcb rcbVar2 = this.b;
        if (rcbVar2 != null) {
            rcbVar2.c();
            this.b = null;
        }
        this.c = o;
        if (pcbVar2 != null) {
            rcb rcbVar3 = new rcb(pcbVar2, 0L, 0L, new xbc(this, r9, (byte) 20));
            this.b = rcbVar3;
            rcb[] rcbVarArr = {rcbVar3};
            if (rcbVar3.f != null && fg7.e1().getBoolean("asr_video_captions", false) && (vn3Var = (rcbVar = this.b).f) != null && (DictationAsr.B((tn3) vn3Var.b) || DictationAsr.z((tn3) rcbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        rcb rcbVar;
        ff8 ff8Var = this.a;
        PhotoViewer photoViewer = ff8Var.a;
        if (this.d || (rcbVar = this.b) == null || rcbVar.f == null) {
            return;
        }
        this.d = true;
        w18 w18Var = this.f;
        if (w18Var == null) {
            w18 w18Var2 = new w18(photoViewer.f0.getContext(), (byte) 1);
            this.f = w18Var2;
            w18Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(gl.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(0);
            this.f.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            mh8 mh8Var = photoViewer.f0;
            w18 w18Var3 = this.f;
            wh8 wh8Var = photoViewer.i3;
            mh8Var.addView(w18Var3, wh8Var != null ? mh8Var.indexOfChild(wh8Var) : -1, uxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (w18Var.getParent() == null) {
            mh8 mh8Var2 = photoViewer.f0;
            w18 w18Var4 = this.f;
            wh8 wh8Var2 = photoViewer.i3;
            mh8Var2.addView(w18Var4, wh8Var2 != null ? mh8Var2.indexOfChild(wh8Var2) : -1, uxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        rcb rcbVar2 = this.b;
        rcbVar2.n = new yxb(ff8Var, (byte) 11);
        rcbVar2.d = 1;
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        float width = (((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : gl.q.x) - gl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        rcbVar2.u = new rc1(textPaint, (byte) 1);
        rcbVar2.v = width * 0.96f;
        Context context = this.f.getContext();
        mh8 mh8Var3 = photoViewer.f0;
        ysb ysbVar = photoViewer.w2;
        vn3 vn3Var = rcbVar2.f;
        uc1 uc1Var = new uc1(context, mh8Var3, ysbVar, vn3Var == null ? "" : io3.t(vn3Var.u()), new xbc(this, rcbVar2, (byte) 21));
        this.e = uc1Var;
        rcbVar2.h(0L, 0L, new gs9(this, uc1Var, rcbVar2));
        w18 w18Var5 = this.f;
        zoa zoaVar = this.j;
        w18Var5.removeCallbacks(zoaVar);
        this.f.postOnAnimation(zoaVar);
    }

    public final void c() {
        rcb rcbVar = this.b;
        if (rcbVar != null) {
            rcbVar.i();
        }
        uc1 uc1Var = this.e;
        if (uc1Var != null) {
            uc1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        w18 w18Var = this.f;
        if (w18Var != null) {
            w18Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        rcb rcbVar = this.b;
        if (rcbVar == null || rcbVar.f == null) {
            return;
        }
        if (this.d) {
            fg7.e1().edit().putBoolean("asr_video_captions", false).apply();
            c();
        } else {
            fg7.e1().edit().putBoolean("asr_video_captions", true).apply();
            b();
        }
        this.a.a();
    }
}
