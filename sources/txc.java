// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class txc extends FrameLayout {
    public final wtc a;
    public sxc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public txc(Activity activity, wtc wtcVar) {
        super(activity);
        this.a = wtcVar;
        setWillNotDraw(true);
        sxc sxcVar = new sxc(activity, wtcVar);
        this.b = sxcVar;
        addView(sxcVar, l3f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, l3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, l3f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new gb9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new gb9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        sxc sxcVar = new sxc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            gb9 gb9Var = new gb9(i, i2, i2, true, null);
            sxcVar.c = gb9Var;
            gb9Var.N(sxcVar);
        } else {
            sxcVar.a = new gb9(i, i2, i2, true, null);
            gb9 gb9Var2 = new gb9(i, i2, i2, true, null);
            sxcVar.b = gb9Var2;
            gb9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        sxcVar.a(i3, z, false);
        sxcVar.setAlpha(0.0f);
        sxcVar.setOnBtnClickedListener(this.b.y);
        addView(sxcVar, l3f.a(53.5f, 53.5f, 1));
        sxc sxcVar2 = this.b;
        this.b = sxcVar;
        sxcVar.animate().alpha(1.0f).setDuration(250L).start();
        sxcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new c98((Object) this, (Object) sxcVar2, (byte) 26)).start();
    }

    public final void c(int i) {
        this.b.a = new gb9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new gb9(R.raw.speaker_to_bt, i, i, true, null);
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
        int F = ft8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new gb9(R.raw.camera_flip2, M, M, true, null);
                    sxc sxcVar = this.b;
                    sxcVar.c.N(sxcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        sxc sxcVar2 = this.b;
                        z3 = z == sxcVar2.w;
                        gb9 gb9Var = z ? sxcVar2.b : sxcVar2.a;
                        gb9Var.N(sxcVar2);
                        gb9Var.u0 = new oxc(this, M, (byte) 1);
                        gb9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        sxc sxcVar3 = this.b;
                        z3 = z == sxcVar3.w;
                        gb9 gb9Var2 = z ? sxcVar3.b : sxcVar3.a;
                        gb9Var2.N(sxcVar3);
                        gb9Var2.u0 = new oxc(this, M, (byte) 0);
                        gb9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new gb9(R.raw.video_stop, M, M, true, null);
                this.b.b = new gb9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                sxc sxcVar4 = this.b;
                sxcVar4.b.N(sxcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = ft8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : ki6.M0(2131742793, null) : ki6.M0(2131743057, null) : z ? ki6.M0(2131742792, null) : ki6.M0(2131742791, null) : ki6.M0(2131742960, null) : z ? ki6.M0(2131742784, null) : ki6.M0(2131742847, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new c98(this, M0, (byte) 25)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(bm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new exc(this, (byte) 2)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new gb9(R.raw.call_mute, M, M, true, null);
            this.b.b = new gb9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            sxc sxcVar5 = this.b;
            sxcVar5.b.N(sxcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = ft8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new c98(this, M0, (byte) 25)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(bm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new exc(this, (byte) 2)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(rxc rxcVar) {
        this.b.setOnBtnClickedListener(rxcVar);
    }
}
