// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gtc extends FrameLayout {
    public final lpc a;
    public ftc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public gtc(Activity activity, lpc lpcVar) {
        super(activity);
        this.a = lpcVar;
        setWillNotDraw(true);
        ftc ftcVar = new ftc(activity, lpcVar);
        this.b = ftcVar;
        addView(ftcVar, sye.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, sye.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, sye.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new k79(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new k79(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        ftc ftcVar = new ftc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            k79 k79Var = new k79(i, i2, i2, true, null);
            ftcVar.c = k79Var;
            k79Var.N(ftcVar);
        } else {
            ftcVar.a = new k79(i, i2, i2, true, null);
            k79 k79Var2 = new k79(i, i2, i2, true, null);
            ftcVar.b = k79Var2;
            k79Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        ftcVar.a(i3, z, false);
        ftcVar.setAlpha(0.0f);
        ftcVar.setOnBtnClickedListener(this.b.y);
        addView(ftcVar, sye.a(53.5f, 53.5f, 1));
        ftc ftcVar2 = this.b;
        this.b = ftcVar;
        ftcVar.animate().alpha(1.0f).setDuration(250L).start();
        ftcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new zi8((Object) this, (Object) ftcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new k79(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new k79(R.raw.speaker_to_bt, i, i, true, null);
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
        int F = np8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new k79(R.raw.camera_flip2, M, M, true, null);
                    ftc ftcVar = this.b;
                    ftcVar.c.N(ftcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        ftc ftcVar2 = this.b;
                        z3 = z == ftcVar2.w;
                        k79 k79Var = z ? ftcVar2.b : ftcVar2.a;
                        k79Var.N(ftcVar2);
                        k79Var.u0 = new btc(this, M, (byte) 1);
                        k79Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        ftc ftcVar3 = this.b;
                        z3 = z == ftcVar3.w;
                        k79 k79Var2 = z ? ftcVar3.b : ftcVar3.a;
                        k79Var2.N(ftcVar3);
                        k79Var2.u0 = new btc(this, M, (byte) 0);
                        k79Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new k79(R.raw.video_stop, M, M, true, null);
                this.b.b = new k79(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                ftc ftcVar4 = this.b;
                ftcVar4.b.N(ftcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = np8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : of6.M0(2131742877, null) : of6.M0(2131743141, null) : z ? of6.M0(2131742876, null) : of6.M0(2131742875, null) : of6.M0(2131743044, null) : z ? of6.M0(2131742868, null) : of6.M0(2131742931, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-ol.M(4.0f)).setDuration(140L).setListener(new zi8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(ol.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new jfb(this, (byte) 25)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new k79(R.raw.call_mute, M, M, true, null);
            this.b.b = new k79(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            ftc ftcVar5 = this.b;
            ftcVar5.b.N(ftcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = np8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-ol.M(4.0f)).setDuration(140L).setListener(new zi8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(ol.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new jfb(this, (byte) 25)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(etc etcVar) {
        this.b.setOnBtnClickedListener(etcVar);
    }
}
