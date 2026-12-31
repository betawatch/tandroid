// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ewf extends FrameLayout {
    public final ksf a;
    public dwf b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public ewf(Activity activity, ksf ksfVar) {
        super(activity);
        this.a = ksfVar;
        setWillNotDraw(true);
        dwf dwfVar = new dwf(activity, ksfVar);
        this.b = dwfVar;
        addView(dwfVar, g2i.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, g2i.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, g2i.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new a79(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new a79(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        dwf dwfVar = new dwf(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            a79 a79Var = new a79(i, i2, i2, true, null);
            dwfVar.c = a79Var;
            a79Var.N(dwfVar);
        } else {
            dwfVar.a = new a79(i, i2, i2, true, null);
            a79 a79Var2 = new a79(i, i2, i2, true, null);
            dwfVar.b = a79Var2;
            a79Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        dwfVar.a(i3, z, false);
        dwfVar.setAlpha(0.0f);
        dwfVar.setOnBtnClickedListener(this.b.y);
        addView(dwfVar, g2i.a(53.5f, 53.5f, 1));
        dwf dwfVar2 = this.b;
        this.b = dwfVar;
        dwfVar.animate().alpha(1.0f).setDuration(250L).start();
        dwfVar2.animate().alpha(0.0f).setDuration(250L).setListener(new j68((Object) this, (Object) dwfVar2, (byte) 27)).start();
    }

    public final void c(int i) {
        this.b.a = new a79(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new a79(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, boolean z, boolean z2) {
        boolean z3;
        String M0;
        TextView textView;
        int visibility;
        TextView textView2;
        if (this.c == i && z == this.b.w) {
            if (getVisibility() != 0) {
                setVisibility(0);
                return;
            }
            return;
        }
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        int M = pm.M(53.5f);
        int F = qp8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new a79(R.raw.camera_flip2, M, M, true, null);
                    dwf dwfVar = this.b;
                    dwfVar.c.N(dwfVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        dwf dwfVar2 = this.b;
                        z3 = z == dwfVar2.w;
                        a79 a79Var = z ? dwfVar2.b : dwfVar2.a;
                        a79Var.N(dwfVar2);
                        a79Var.v0 = new zvf(this, M, (byte) 1);
                        a79Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        dwf dwfVar3 = this.b;
                        z3 = z == dwfVar3.w;
                        a79 a79Var2 = z ? dwfVar3.b : dwfVar3.a;
                        a79Var2.N(dwfVar3);
                        a79Var2.v0 = new zvf(this, M, (byte) 0);
                        a79Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new a79(R.raw.video_stop, M, M, true, null);
                this.b.b = new a79(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                dwf dwfVar4 = this.b;
                dwfVar4.b.N(dwfVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = qp8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : rf6.M0(2131742647, null) : rf6.M0(2131742911, null) : z ? rf6.M0(2131742646, null) : rf6.M0(2131742645, null) : rf6.M0(2131742814, null) : z ? rf6.M0(2131742638, null) : rf6.M0(2131742701, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-pm.M(4.0f)).setDuration(140L).setListener(new j68(this, M0, (byte) 26)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(pm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new jsf(this, (byte) 6)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new a79(R.raw.call_mute, M, M, true, null);
            this.b.b = new a79(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            dwf dwfVar5 = this.b;
            dwfVar5.b.N(dwfVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = qp8.F(i);
        if (F22 == 0) {
        }
        setContentDescription(M0);
        textView = this.d;
        visibility = textView.getVisibility();
        textView2 = this.e;
        if (visibility != 8) {
        }
        if (textView2.getText().equals(M0)) {
        }
        textView.animate().alpha(0.0f).translationY(-pm.M(4.0f)).setDuration(140L).setListener(new j68(this, M0, (byte) 26)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(pm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new jsf(this, (byte) 6)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(cwf cwfVar) {
        this.b.setOnBtnClickedListener(cwfVar);
    }
}
