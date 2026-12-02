// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class og8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z31 b;

    public /* synthetic */ og8(z31 z31Var, byte b) {
        this.a = b;
        this.b = z31Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        en2 en2Var;
        byte b = this.a;
        z31 z31Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) z31Var.c;
                mh8 mh8Var = photoViewer.F2;
                if (mh8Var != null) {
                    rkc rkcVar = photoViewer.G2;
                    if (mh8Var.e != rkcVar) {
                        mh8Var.c = false;
                        mh8Var.d = false;
                        if (mh8Var.b) {
                            mh8Var.a++;
                            mh8Var.b = false;
                        }
                        mh8Var.setImageResource(R.color.transparent);
                    }
                    if (rkcVar != null) {
                        y74 y74Var = rkcVar.d;
                        if (y74Var != null) {
                            try {
                                y74Var.y1();
                                jq4 jq4Var = y74Var.S;
                                if (jq4Var != null && (en2Var = jq4Var.L) != null) {
                                    int i = en2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = rkcVar.U() - rkcVar.S();
                        if (!mh8Var.c && !mh8Var.d && !mh8Var.b && U < 5250.0f) {
                            Uri uri = rkcVar.G;
                            int i2 = mh8Var.a + 1;
                            mh8Var.a = i2;
                            Utilities.e.c(new j95((Object) mh8Var, (Object) uri, i2, (byte) 24));
                            mh8Var.b = true;
                        }
                    }
                    mh8Var.e = rkcVar;
                    break;
                }
                break;
            case 1:
                mh8 mh8Var2 = ((PhotoViewer) z31Var.c).F2;
                int i3 = mh8.r;
                mh8Var2.a();
                break;
            default:
                mh8 mh8Var3 = ((PhotoViewer) z31Var.c).F2;
                int i4 = mh8.r;
                mh8Var3.a();
                break;
        }
    }
}
