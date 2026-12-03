// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class htc extends FrameLayout {
    public final mpc a;
    public gtc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public htc(Activity activity, mpc mpcVar) {
        super(activity);
        this.a = mpcVar;
        setWillNotDraw(true);
        gtc gtcVar = new gtc(activity, mpcVar);
        this.b = gtcVar;
        addView(gtcVar, tye.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, tye.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, tye.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new l79(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new l79(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        gtc gtcVar = new gtc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            l79 l79Var = new l79(i, i2, i2, true, null);
            gtcVar.c = l79Var;
            l79Var.M(gtcVar);
        } else {
            gtcVar.a = new l79(i, i2, i2, true, null);
            l79 l79Var2 = new l79(i, i2, i2, true, null);
            gtcVar.b = l79Var2;
            l79Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        gtcVar.a(i3, z, false);
        gtcVar.setAlpha(0.0f);
        gtcVar.setOnBtnClickedListener(this.b.y);
        addView(gtcVar, tye.a(53.5f, 53.5f, 1));
        gtc gtcVar2 = this.b;
        this.b = gtcVar;
        gtcVar.animate().alpha(1.0f).setDuration(250L).start();
        gtcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new aj8((Object) this, (Object) gtcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new l79(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new l79(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = ol.M(53.5f);
        int F = op8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new l79(R.raw.camera_flip2, M, M, true, null);
                    gtc gtcVar = this.b;
                    gtcVar.c.M(gtcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        gtc gtcVar2 = this.b;
                        z3 = z == gtcVar2.w;
                        l79 l79Var = z ? gtcVar2.b : gtcVar2.a;
                        l79Var.M(gtcVar2);
                        l79Var.u0 = new ctc(this, M, (byte) 1);
                        l79Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        gtc gtcVar3 = this.b;
                        z3 = z == gtcVar3.w;
                        l79 l79Var2 = z ? gtcVar3.b : gtcVar3.a;
                        l79Var2.M(gtcVar3);
                        l79Var2.u0 = new ctc(this, M, (byte) 0);
                        l79Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new l79(R.raw.video_stop, M, M, true, null);
                this.b.b = new l79(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                gtc gtcVar4 = this.b;
                gtcVar4.b.M(gtcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = op8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : pf6.M0(2131742877, null) : pf6.M0(2131743141, null) : z ? pf6.M0(2131742876, null) : pf6.M0(2131742875, null) : pf6.M0(2131743044, null) : z ? pf6.M0(2131742868, null) : pf6.M0(2131742931, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-ol.M(4.0f)).setDuration(140L).setListener(new aj8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(ol.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new kfb(this, (byte) 25)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new l79(R.raw.call_mute, M, M, true, null);
            this.b.b = new l79(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            gtc gtcVar5 = this.b;
            gtcVar5.b.M(gtcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = op8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-ol.M(4.0f)).setDuration(140L).setListener(new aj8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(ol.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new kfb(this, (byte) 25)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(ftc ftcVar) {
        this.b.setOnBtnClickedListener(ftcVar);
    }
}
