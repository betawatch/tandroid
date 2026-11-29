// default package

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class mq4 extends vr2 {
    public boolean M;
    public boolean N;
    public final a54 K = new a54((Object) new lq4(this), (byte) 4);
    public final h56 L = new h56(this);
    public boolean O = true;

    public mq4() {
        final byte b = 1;
        ((op) this.e.d).f("android:support:lifecycle", new nr2(this, b));
        final byte b2 = 0;
        o(new uu2(this) { // from class: kq4
            public final /* synthetic */ mq4 b;

            {
                this.b = this;
            }

            @Override // uu2
            public final void accept(Object obj) {
                byte b3 = b2;
                mq4 mq4Var = this.b;
                switch (b3) {
                    case 0:
                        mq4Var.K.O();
                        break;
                    default:
                        mq4Var.K.O();
                        break;
                }
            }
        });
        this.F.add(new uu2(this) { // from class: kq4
            public final /* synthetic */ mq4 b;

            {
                this.b = this;
            }

            @Override // uu2
            public final void accept(Object obj) {
                byte b3 = b;
                mq4 mq4Var = this.b;
                switch (b3) {
                    case 0:
                        mq4Var.K.O();
                        break;
                    default:
                        mq4Var.K.O();
                        break;
                }
            }
        });
        or2 or2Var = new or2(this, b);
        yx2 yx2Var = this.b;
        yx2Var.getClass();
        if (((vr2) yx2Var.c) != null) {
            or2Var.a();
        }
        ((CopyOnWriteArraySet) yx2Var.b).add(or2Var);
    }

    public static boolean v(mr4 mr4Var) {
        boolean z = false;
        for (jq4 jq4Var : mr4Var.c.s()) {
            if (jq4Var != null) {
                lq4 lq4Var = jq4Var.L;
                if ((lq4Var == null ? null : lq4Var.e) != null) {
                    z |= v(jq4Var.l());
                }
                if (jq4Var.e0.b.compareTo(w46.d) >= 0) {
                    h56 h56Var = jq4Var.e0;
                    h56Var.d("setCurrentState");
                    h56Var.f(w46.c);
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r0.equals("--list-dumpables") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if (r0.equals("--dump-dumpable") != false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    break;
                case 472614934:
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.M);
        printWriter.print(" mResumed=");
        printWriter.print(this.N);
        printWriter.print(" mStopped=");
        printWriter.print(this.O);
        if (getApplication() != null) {
            new pk4(this, f()).k(str3, printWriter);
        }
        ((lq4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // vr2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.O();
        super.onActivityResult(i, i2, intent);
    }

    @Override // vr2, ur2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(v46.ON_CREATE);
        nr4 nr4Var = ((lq4) this.K.b).d;
        nr4Var.H = false;
        nr4Var.I = false;
        nr4Var.O.g = false;
        nr4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        nq4 nq4Var = (nq4) ((lq4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return nq4Var == null ? super.onCreateView(str, context, attributeSet) : nq4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((lq4) this.K.b).d.l();
        this.L.e(v46.ON_DESTROY);
    }

    @Override // vr2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((lq4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((lq4) this.K.b).d.u(5);
        this.L.e(v46.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(v46.ON_RESUME);
        nr4 nr4Var = ((lq4) this.K.b).d;
        nr4Var.H = false;
        nr4Var.I = false;
        nr4Var.O.g = false;
        nr4Var.u(7);
    }

    @Override // vr2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.O();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        a54 a54Var = this.K;
        a54Var.O();
        super.onResume();
        this.N = true;
        ((lq4) a54Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        a54 a54Var = this.K;
        a54Var.O();
        lq4 lq4Var = (lq4) a54Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            nr4 nr4Var = lq4Var.d;
            nr4Var.H = false;
            nr4Var.I = false;
            nr4Var.O.g = false;
            nr4Var.u(4);
        }
        lq4Var.d.A(true);
        this.L.e(v46.ON_START);
        nr4 nr4Var2 = lq4Var.d;
        nr4Var2.H = false;
        nr4Var2.I = false;
        nr4Var2.O.g = false;
        nr4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.O();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(u())) {
        }
        nr4 nr4Var = ((lq4) this.K.b).d;
        nr4Var.I = true;
        nr4Var.O.g = true;
        nr4Var.u(4);
        this.L.e(v46.ON_STOP);
    }

    public final nr4 u() {
        return ((lq4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        nq4 nq4Var = (nq4) ((lq4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return nq4Var == null ? super.onCreateView(view, str, context, attributeSet) : nq4Var;
    }
}
