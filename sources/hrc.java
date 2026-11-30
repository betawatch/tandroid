// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hrc extends FrameLayout {
    public final jnc a;
    public grc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public hrc(Activity activity, jnc jncVar) {
        super(activity);
        this.a = jncVar;
        setWillNotDraw(true);
        grc grcVar = new grc(activity, jncVar);
        this.b = grcVar;
        addView(grcVar, rwe.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, rwe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, rwe.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new p59(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new p59(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        grc grcVar = new grc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            p59 p59Var = new p59(i, i2, i2, true, null);
            grcVar.c = p59Var;
            p59Var.M(grcVar);
        } else {
            grcVar.a = new p59(i, i2, i2, true, null);
            p59 p59Var2 = new p59(i, i2, i2, true, null);
            grcVar.b = p59Var2;
            p59Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        grcVar.a(i3, z, false);
        grcVar.setAlpha(0.0f);
        grcVar.setOnBtnClickedListener(this.b.y);
        addView(grcVar, rwe.a(53.5f, 53.5f, 1));
        grc grcVar2 = this.b;
        this.b = grcVar;
        grcVar.animate().alpha(1.0f).setDuration(250L).start();
        grcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new fh8((Object) this, (Object) grcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new p59(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new p59(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = hl.M(53.5f);
        int F = tn8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new p59(R.raw.camera_flip2, M, M, true, null);
                    grc grcVar = this.b;
                    grcVar.c.M(grcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        grc grcVar2 = this.b;
                        z3 = z == grcVar2.w;
                        p59 p59Var = z ? grcVar2.b : grcVar2.a;
                        p59Var.M(grcVar2);
                        p59Var.u0 = new crc(this, M, (byte) 1);
                        p59Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        grc grcVar3 = this.b;
                        z3 = z == grcVar3.w;
                        p59 p59Var2 = z ? grcVar3.b : grcVar3.a;
                        p59Var2.M(grcVar3);
                        p59Var2.u0 = new crc(this, M, (byte) 0);
                        p59Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new p59(R.raw.video_stop, M, M, true, null);
                this.b.b = new p59(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                grc grcVar4 = this.b;
                grcVar4.b.M(grcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = tn8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : xd6.M0(2131742883, null) : xd6.M0(2131743147, null) : z ? xd6.M0(2131742882, null) : xd6.M0(2131742881, null) : xd6.M0(2131743050, null) : z ? xd6.M0(2131742874, null) : xd6.M0(2131742937, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-hl.M(4.0f)).setDuration(140L).setListener(new fh8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(hl.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new mqb(this, (byte) 23)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new p59(R.raw.call_mute, M, M, true, null);
            this.b.b = new p59(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            grc grcVar5 = this.b;
            grcVar5.b.M(grcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = tn8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-hl.M(4.0f)).setDuration(140L).setListener(new fh8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(hl.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new mqb(this, (byte) 23)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(frc frcVar) {
        this.b.setOnBtnClickedListener(frcVar);
    }
}
