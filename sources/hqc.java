// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hqc extends FrameLayout {
    public final mmc a;
    public gqc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public hqc(Activity activity, mmc mmcVar) {
        super(activity);
        this.a = mmcVar;
        setWillNotDraw(true);
        gqc gqcVar = new gqc(activity, mmcVar);
        this.b = gqcVar;
        addView(gqcVar, dve.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, dve.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, dve.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new q49(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new q49(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        gqc gqcVar = new gqc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            q49 q49Var = new q49(i, i2, i2, true, null);
            gqcVar.c = q49Var;
            q49Var.M(gqcVar);
        } else {
            gqcVar.a = new q49(i, i2, i2, true, null);
            q49 q49Var2 = new q49(i, i2, i2, true, null);
            gqcVar.b = q49Var2;
            q49Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        gqcVar.a(i3, z, false);
        gqcVar.setAlpha(0.0f);
        gqcVar.setOnBtnClickedListener(this.b.y);
        addView(gqcVar, dve.a(53.5f, 53.5f, 1));
        gqc gqcVar2 = this.b;
        this.b = gqcVar;
        gqcVar.animate().alpha(1.0f).setDuration(250L).start();
        gqcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new gg8((Object) this, (Object) gqcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new q49(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new q49(R.raw.speaker_to_bt, i, i, true, null);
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
        int L = hm.L(53.5f);
        int F = um8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, L, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new q49(R.raw.camera_flip2, L, L, true, null);
                    gqc gqcVar = this.b;
                    gqcVar.c.M(gqcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        gqc gqcVar2 = this.b;
                        z3 = z == gqcVar2.w;
                        q49 q49Var = z ? gqcVar2.b : gqcVar2.a;
                        q49Var.M(gqcVar2);
                        q49Var.u0 = new cqc(this, L, (byte) 1);
                        q49Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, L, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(L);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        gqc gqcVar3 = this.b;
                        z3 = z == gqcVar3.w;
                        q49 q49Var2 = z ? gqcVar3.b : gqcVar3.a;
                        q49Var2.M(gqcVar3);
                        q49Var2.u0 = new cqc(this, L, (byte) 0);
                        q49Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, L, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(L);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new q49(R.raw.video_stop, L, L, true, null);
                this.b.b = new q49(R.raw.video_stop, L, L, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                gqc gqcVar4 = this.b;
                gqcVar4.b.M(gqcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = um8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : nd6.M0(2131742859, null) : nd6.M0(2131743123, null) : z ? nd6.M0(2131742858, null) : nd6.M0(2131742857, null) : nd6.M0(2131743026, null) : z ? nd6.M0(2131742850, null) : nd6.M0(2131742913, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-hm.L(4.0f)).setDuration(140L).setListener(new gg8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(hm.L(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new ocb(this, (byte) 25)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new q49(R.raw.call_mute, L, L, true, null);
            this.b.b = new q49(R.raw.call_mute, L, L, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            gqc gqcVar5 = this.b;
            gqcVar5.b.M(gqcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = um8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-hm.L(4.0f)).setDuration(140L).setListener(new gg8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(hm.L(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new ocb(this, (byte) 25)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(fqc fqcVar) {
        this.b.setOnBtnClickedListener(fqcVar);
    }
}
