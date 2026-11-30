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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class mq4 extends zq2 {
    public boolean M;
    public boolean N;
    public final h44 K = new h44((Object) new lq4(this), (byte) 4);
    public final p56 L = new p56(this);
    public boolean O = true;

    public mq4() {
        final byte b = 1;
        ((oo) this.e.d).f("android:support:lifecycle", new rq2(this, b));
        final byte b2 = 0;
        o(new yt2(this) { // from class: kq4
            public final /* synthetic */ mq4 b;

            {
                this.b = this;
            }

            @Override // yt2
            public final void accept(Object obj) {
                byte b3 = b2;
                mq4 mq4Var = this.b;
                switch (b3) {
                    case 0:
                        mq4Var.K.P();
                        break;
                    default:
                        mq4Var.K.P();
                        break;
                }
            }
        });
        this.F.add(new yt2(this) { // from class: kq4
            public final /* synthetic */ mq4 b;

            {
                this.b = this;
            }

            @Override // yt2
            public final void accept(Object obj) {
                byte b3 = b;
                mq4 mq4Var = this.b;
                switch (b3) {
                    case 0:
                        mq4Var.K.P();
                        break;
                    default:
                        mq4Var.K.P();
                        break;
                }
            }
        });
        sq2 sq2Var = new sq2(this, b);
        dx2 dx2Var = this.b;
        dx2Var.getClass();
        if (((zq2) dx2Var.c) != null) {
            sq2Var.a();
        }
        ((CopyOnWriteArraySet) dx2Var.b).add(sq2Var);
    }

    public static boolean v(mr4 mr4Var) {
        boolean z = false;
        for (jq4 jq4Var : mr4Var.c.u()) {
            if (jq4Var != null) {
                lq4 lq4Var = jq4Var.L;
                if ((lq4Var == null ? null : lq4Var.e) != null) {
                    z |= v(jq4Var.l());
                }
                if (jq4Var.e0.b.compareTo(e56.d) >= 0) {
                    p56 p56Var = jq4Var.e0;
                    p56Var.d("setCurrentState");
                    p56Var.f(e56.c);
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
            new ao4(this, f()).v(str3, printWriter);
        }
        ((lq4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // zq2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override // zq2, yq2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(d56.ON_CREATE);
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
        this.L.e(d56.ON_DESTROY);
    }

    @Override // zq2, android.app.Activity, android.view.Window.Callback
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
        this.L.e(d56.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(d56.ON_RESUME);
        nr4 nr4Var = ((lq4) this.K.b).d;
        nr4Var.H = false;
        nr4Var.I = false;
        nr4Var.O.g = false;
        nr4Var.u(7);
    }

    @Override // zq2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.P();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        h44 h44Var = this.K;
        h44Var.P();
        super.onResume();
        this.N = true;
        ((lq4) h44Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        h44 h44Var = this.K;
        h44Var.P();
        lq4 lq4Var = (lq4) h44Var.b;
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
        this.L.e(d56.ON_START);
        nr4 nr4Var2 = lq4Var.d;
        nr4Var2.H = false;
        nr4Var2.I = false;
        nr4Var2.O.g = false;
        nr4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.P();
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
        this.L.e(d56.ON_STOP);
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
