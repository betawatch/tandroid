// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a1d extends FrameLayout {
    public final dxc a;
    public z0d b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public a1d(Activity activity, dxc dxcVar) {
        super(activity);
        this.a = dxcVar;
        setWillNotDraw(true);
        z0d z0dVar = new z0d(activity, dxcVar);
        this.b = z0dVar;
        addView(z0dVar, o6f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, o6f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, o6f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new cd9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new cd9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        z0d z0dVar = new z0d(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            cd9 cd9Var = new cd9(i, i2, i2, true, null);
            z0dVar.c = cd9Var;
            cd9Var.N(z0dVar);
        } else {
            z0dVar.a = new cd9(i, i2, i2, true, null);
            cd9 cd9Var2 = new cd9(i, i2, i2, true, null);
            z0dVar.b = cd9Var2;
            cd9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        z0dVar.a(i3, z, false);
        z0dVar.setAlpha(0.0f);
        z0dVar.setOnBtnClickedListener(this.b.y);
        addView(z0dVar, o6f.a(53.5f, 53.5f, 1));
        z0d z0dVar2 = this.b;
        this.b = z0dVar;
        z0dVar.animate().alpha(1.0f).setDuration(250L).start();
        z0dVar2.animate().alpha(0.0f).setDuration(250L).setListener(new sa8((Object) this, (Object) z0dVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new cd9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new cd9(R.raw.speaker_to_bt, i, i, true, null);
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
        int F = vu8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new cd9(R.raw.camera_flip2, M, M, true, null);
                    z0d z0dVar = this.b;
                    z0dVar.c.N(z0dVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        z0d z0dVar2 = this.b;
                        z3 = z == z0dVar2.w;
                        cd9 cd9Var = z ? z0dVar2.b : z0dVar2.a;
                        cd9Var.N(z0dVar2);
                        cd9Var.s0 = new v0d(this, M, (byte) 1);
                        cd9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        z0d z0dVar3 = this.b;
                        z3 = z == z0dVar3.w;
                        cd9 cd9Var2 = z ? z0dVar3.b : z0dVar3.a;
                        cd9Var2.N(z0dVar3);
                        cd9Var2.s0 = new v0d(this, M, (byte) 0);
                        cd9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new cd9(R.raw.video_stop, M, M, true, null);
                this.b.b = new cd9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                z0d z0dVar4 = this.b;
                z0dVar4.b.N(z0dVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = vu8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : wi6.M0(2131742712, null) : wi6.M0(2131742976, null) : z ? wi6.M0(2131742711, null) : wi6.M0(2131742710, null) : wi6.M0(2131742879, null) : z ? wi6.M0(2131742703, null) : wi6.M0(2131742766, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new sa8(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(bm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new l0d(this, (byte) 2)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new cd9(R.raw.call_mute, M, M, true, null);
            this.b.b = new cd9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            z0d z0dVar5 = this.b;
            z0dVar5.b.N(z0dVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = vu8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new sa8(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(bm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new l0d(this, (byte) 2)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(y0d y0dVar) {
        this.b.setOnBtnClickedListener(y0dVar);
    }
}
