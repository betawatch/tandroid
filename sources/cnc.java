// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cnc {
    public final dh8 a;
    public afb b;
    public String c;
    public boolean d;
    public hd1 e;
    public v38 f;
    public ArrayList g;
    public xeb h;
    public boolean i;
    public final wqa j = new wqa(this, (byte) 13);

    public cnc(dh8 dh8Var) {
        this.a = dh8Var;
    }

    public final void a(int i, yeb yebVar) {
        afb afbVar;
        oo3 oo3Var;
        yeb yebVar2 = (yebVar == null || DictationAsr.H(i)) ? yebVar : null;
        String c = yebVar2 == null ? null : yebVar2.c();
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        c();
        afb afbVar2 = this.b;
        if (afbVar2 != null) {
            afbVar2.c();
            this.b = null;
        }
        this.c = c;
        if (yebVar2 != null) {
            afb afbVar3 = new afb(yebVar2, 0L, 0L, new umc(this, r9, (byte) 2));
            this.b = afbVar3;
            afb[] afbVarArr = {afbVar3};
            if (afbVar3.f != null && kh7.e1().getBoolean("asr_video_captions", false) && (oo3Var = (afbVar = this.b).f) != null && (DictationAsr.F((mo3) oo3Var.b) || DictationAsr.B((mo3) afbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        afb afbVar;
        dh8 dh8Var = this.a;
        PhotoViewer photoViewer = dh8Var.a;
        if (this.d || (afbVar = this.b) == null || afbVar.f == null) {
            return;
        }
        this.d = true;
        v38 v38Var = this.f;
        byte b = 3;
        if (v38Var == null) {
            v38 v38Var2 = new v38(photoViewer.f0.getContext(), (byte) 1);
            this.f = v38Var2;
            v38Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(pl.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(0);
            this.f.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            kj8 kj8Var = photoViewer.f0;
            v38 v38Var3 = this.f;
            uj8 uj8Var = photoViewer.i3;
            kj8Var.addView(v38Var3, uj8Var != null ? kj8Var.indexOfChild(uj8Var) : -1, j0f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (v38Var.getParent() == null) {
            kj8 kj8Var2 = photoViewer.f0;
            v38 v38Var4 = this.f;
            uj8 uj8Var2 = photoViewer.i3;
            kj8Var2.addView(v38Var4, uj8Var2 != null ? kj8Var2.indexOfChild(uj8Var2) : -1, j0f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        afb afbVar2 = this.b;
        afbVar2.n = new t0c(dh8Var, (byte) 10);
        afbVar2.d = 1;
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        float width = (((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : pl.q.x) - pl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        afbVar2.u = new ed1(textPaint, (byte) 1);
        afbVar2.v = width * 0.96f;
        Context context = this.f.getContext();
        kj8 kj8Var3 = photoViewer.f0;
        hvb hvbVar = photoViewer.w2;
        oo3 oo3Var = afbVar2.f;
        hd1 hd1Var = new hd1(context, kj8Var3, hvbVar, oo3Var == null ? "" : dp3.t(oo3Var.t()), new umc(this, afbVar2, b));
        this.e = hd1Var;
        afbVar2.h(0L, 0L, new du9(this, hd1Var, afbVar2));
        v38 v38Var5 = this.f;
        wqa wqaVar = this.j;
        v38Var5.removeCallbacks(wqaVar);
        this.f.postOnAnimation(wqaVar);
    }

    public final void c() {
        afb afbVar = this.b;
        if (afbVar != null) {
            afbVar.i();
        }
        hd1 hd1Var = this.e;
        if (hd1Var != null) {
            hd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        v38 v38Var = this.f;
        if (v38Var != null) {
            v38Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        afb afbVar = this.b;
        if (afbVar == null || afbVar.f == null) {
            return;
        }
        if (this.d) {
            kh7.e1().edit().putBoolean("asr_video_captions", false).apply();
            c();
        } else {
            kh7.e1().edit().putBoolean("asr_video_captions", true).apply();
            b();
        }
        this.a.a();
    }
}
