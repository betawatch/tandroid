// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dvc extends FrameLayout {
    public final irc a;
    public cvc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public dvc(Activity activity, irc ircVar) {
        super(activity);
        this.a = ircVar;
        setWillNotDraw(true);
        cvc cvcVar = new cvc(activity, ircVar);
        this.b = cvcVar;
        addView(cvcVar, n0f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, n0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, n0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new d99(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new d99(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        cvc cvcVar = new cvc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            d99 d99Var = new d99(i, i2, i2, true, null);
            cvcVar.c = d99Var;
            d99Var.N(cvcVar);
        } else {
            cvcVar.a = new d99(i, i2, i2, true, null);
            d99 d99Var2 = new d99(i, i2, i2, true, null);
            cvcVar.b = d99Var2;
            d99Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        cvcVar.a(i3, z, false);
        cvcVar.setAlpha(0.0f);
        cvcVar.setOnBtnClickedListener(this.b.y);
        addView(cvcVar, n0f.a(53.5f, 53.5f, 1));
        cvc cvcVar2 = this.b;
        this.b = cvcVar;
        cvcVar.animate().alpha(1.0f).setDuration(250L).start();
        cvcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new li8((Object) this, (Object) cvcVar2, (byte) 25)).start();
    }

    public final void c(int i) {
        this.b.a = new d99(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new d99(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = ul.M(53.5f);
        int F = er8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new d99(R.raw.camera_flip2, M, M, true, null);
                    cvc cvcVar = this.b;
                    cvcVar.c.N(cvcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        cvc cvcVar2 = this.b;
                        z3 = z == cvcVar2.w;
                        d99 d99Var = z ? cvcVar2.b : cvcVar2.a;
                        d99Var.N(cvcVar2);
                        d99Var.u0 = new yuc(this, M, (byte) 1);
                        d99Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        cvc cvcVar3 = this.b;
                        z3 = z == cvcVar3.w;
                        d99 d99Var2 = z ? cvcVar3.b : cvcVar3.a;
                        d99Var2.N(cvcVar3);
                        d99Var2.u0 = new yuc(this, M, (byte) 0);
                        d99Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new d99(R.raw.video_stop, M, M, true, null);
                this.b.b = new d99(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                cvc cvcVar4 = this.b;
                cvcVar4.b.N(cvcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = er8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : fg6.M0(2131742833, null) : fg6.M0(2131743097, null) : z ? fg6.M0(2131742832, null) : fg6.M0(2131742831, null) : fg6.M0(2131743000, null) : z ? fg6.M0(2131742824, null) : fg6.M0(2131742887, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-ul.M(4.0f)).setDuration(140L).setListener(new li8(this, M0, (byte) 24)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(ul.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new tcb(this, (byte) 29)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new d99(R.raw.call_mute, M, M, true, null);
            this.b.b = new d99(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            cvc cvcVar5 = this.b;
            cvcVar5.b.N(cvcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = er8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-ul.M(4.0f)).setDuration(140L).setListener(new li8(this, M0, (byte) 24)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(ul.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new tcb(this, (byte) 29)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(bvc bvcVar) {
        this.b.setOnBtnClickedListener(bvcVar);
    }
}
