// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ih8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t41 b;

    public /* synthetic */ ih8(t41 t41Var, byte b) {
        this.a = b;
        this.b = t41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        jm2 jm2Var;
        byte b = this.a;
        t41 t41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) t41Var.c;
                fi8 fi8Var = photoViewer.I2;
                if (fi8Var != null) {
                    bof bofVar = photoViewer.J2;
                    if (fi8Var.e != bofVar) {
                        fi8Var.c = false;
                        fi8Var.d = false;
                        if (fi8Var.b) {
                            fi8Var.a++;
                            fi8Var.b = false;
                        }
                        fi8Var.setImageResource(R.color.transparent);
                    }
                    if (bofVar != null) {
                        e84 e84Var = bofVar.d;
                        if (e84Var != null) {
                            try {
                                e84Var.B1();
                                qq4 qq4Var = e84Var.S;
                                if (qq4Var != null && (jm2Var = qq4Var.L) != null) {
                                    int i = jm2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = bofVar.U() - bofVar.S();
                        if (!fi8Var.c && !fi8Var.d && !fi8Var.b && U < 5250.0f) {
                            Uri uri = bofVar.J;
                            int i2 = fi8Var.a + 1;
                            fi8Var.a = i2;
                            Utilities.e.b(new t85((Object) fi8Var, (Object) uri, i2, (byte) 26));
                            fi8Var.b = true;
                        }
                    }
                    fi8Var.e = bofVar;
                    break;
                }
                break;
            case 1:
                fi8 fi8Var2 = ((PhotoViewer) t41Var.c).I2;
                int i3 = fi8.r;
                fi8Var2.a();
                break;
            default:
                fi8 fi8Var3 = ((PhotoViewer) t41Var.c).I2;
                int i4 = fi8.r;
                fi8Var3.a();
                break;
        }
    }
}
