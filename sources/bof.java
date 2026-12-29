// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bof extends FrameLayout {
    public final gkf a;
    public aof b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public bof(Activity activity, gkf gkfVar) {
        super(activity);
        this.a = gkfVar;
        setWillNotDraw(true);
        aof aofVar = new aof(activity, gkfVar);
        this.b = aofVar;
        addView(aofVar, euh.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, euh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, euh.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new ic9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new ic9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        aof aofVar = new aof(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            ic9 ic9Var = new ic9(i, i2, i2, true, null);
            aofVar.c = ic9Var;
            ic9Var.N(aofVar);
        } else {
            aofVar.a = new ic9(i, i2, i2, true, null);
            ic9 ic9Var2 = new ic9(i, i2, i2, true, null);
            aofVar.b = ic9Var2;
            ic9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        aofVar.a(i3, z, false);
        aofVar.setAlpha(0.0f);
        aofVar.setOnBtnClickedListener(this.b.y);
        addView(aofVar, euh.a(53.5f, 53.5f, 1));
        aof aofVar2 = this.b;
        this.b = aofVar;
        aofVar.animate().alpha(1.0f).setDuration(250L).start();
        aofVar2.animate().alpha(0.0f).setDuration(250L).setListener(new wa8((Object) this, (Object) aofVar2, (byte) 27)).start();
    }

    public final void c(int i) {
        this.b.a = new ic9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new ic9(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = nm.M(53.5f);
        int F = nu8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new ic9(R.raw.camera_flip2, M, M, true, null);
                    aof aofVar = this.b;
                    aofVar.c.N(aofVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        aof aofVar2 = this.b;
                        z3 = z == aofVar2.w;
                        ic9 ic9Var = z ? aofVar2.b : aofVar2.a;
                        ic9Var.N(aofVar2);
                        ic9Var.v0 = new wnf(this, M, (byte) 1);
                        ic9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        aof aofVar3 = this.b;
                        z3 = z == aofVar3.w;
                        ic9 ic9Var2 = z ? aofVar3.b : aofVar3.a;
                        ic9Var2.N(aofVar3);
                        ic9Var2.v0 = new wnf(this, M, (byte) 0);
                        ic9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new ic9(R.raw.video_stop, M, M, true, null);
                this.b.b = new ic9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                aof aofVar4 = this.b;
                aofVar4.b.N(aofVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = nu8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : fj6.M0(2131742649, null) : fj6.M0(2131742913, null) : z ? fj6.M0(2131742648, null) : fj6.M0(2131742647, null) : fj6.M0(2131742816, null) : z ? fj6.M0(2131742640, null) : fj6.M0(2131742703, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-nm.M(4.0f)).setDuration(140L).setListener(new wa8(this, M0, (byte) 26)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(nm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new fkf(this, (byte) 6)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new ic9(R.raw.call_mute, M, M, true, null);
            this.b.b = new ic9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            aof aofVar5 = this.b;
            aofVar5.b.N(aofVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = nu8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-nm.M(4.0f)).setDuration(140L).setListener(new wa8(this, M0, (byte) 26)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(nm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new fkf(this, (byte) 6)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(znf znfVar) {
        this.b.setOnBtnClickedListener(znfVar);
    }
}
