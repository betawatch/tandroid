// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oxc extends FrameLayout {
    public final stc a;
    public nxc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public oxc(Activity activity, stc stcVar) {
        super(activity);
        this.a = stcVar;
        setWillNotDraw(true);
        nxc nxcVar = new nxc(activity, stcVar);
        this.b = nxcVar;
        addView(nxcVar, h3f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, h3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, h3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new db9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new db9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        nxc nxcVar = new nxc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            db9 db9Var = new db9(i, i2, i2, true, null);
            nxcVar.c = db9Var;
            db9Var.N(nxcVar);
        } else {
            nxcVar.a = new db9(i, i2, i2, true, null);
            db9 db9Var2 = new db9(i, i2, i2, true, null);
            nxcVar.b = db9Var2;
            db9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        nxcVar.a(i3, z, false);
        nxcVar.setAlpha(0.0f);
        nxcVar.setOnBtnClickedListener(this.b.y);
        addView(nxcVar, h3f.a(53.5f, 53.5f, 1));
        nxc nxcVar2 = this.b;
        this.b = nxcVar;
        nxcVar.animate().alpha(1.0f).setDuration(250L).start();
        nxcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new z88((Object) this, (Object) nxcVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new db9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new db9(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = bm.M(53.5f);
        int F = ct8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new db9(R.raw.camera_flip2, M, M, true, null);
                    nxc nxcVar = this.b;
                    nxcVar.c.N(nxcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        nxc nxcVar2 = this.b;
                        z3 = z == nxcVar2.w;
                        db9 db9Var = z ? nxcVar2.b : nxcVar2.a;
                        db9Var.N(nxcVar2);
                        db9Var.u0 = new jxc(this, M, (byte) 1);
                        db9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        nxc nxcVar3 = this.b;
                        z3 = z == nxcVar3.w;
                        db9 db9Var2 = z ? nxcVar3.b : nxcVar3.a;
                        db9Var2.N(nxcVar3);
                        db9Var2.u0 = new jxc(this, M, (byte) 0);
                        db9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new db9(R.raw.video_stop, M, M, true, null);
                this.b.b = new db9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                nxc nxcVar4 = this.b;
                nxcVar4.b.N(nxcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = ct8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : hi6.M0(2131742793, null) : hi6.M0(2131743057, null) : z ? hi6.M0(2131742792, null) : hi6.M0(2131742791, null) : hi6.M0(2131742960, null) : z ? hi6.M0(2131742784, null) : hi6.M0(2131742847, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new z88(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(bm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new zwc(this, (byte) 2)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new db9(R.raw.call_mute, M, M, true, null);
            this.b.b = new db9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            nxc nxcVar5 = this.b;
            nxcVar5.b.N(nxcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = ct8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new z88(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(bm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new zwc(this, (byte) 2)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(mxc mxcVar) {
        this.b.setOnBtnClickedListener(mxcVar);
    }
}
