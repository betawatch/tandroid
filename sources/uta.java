// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uta extends to9 {
    public final Context c;
    public final /* synthetic */ SessionsActivity d;

    public uta(SessionsActivity sessionsActivity, Context context) {
        this.d = sessionsActivity;
        this.c = context;
        C(true);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i;
        int i2;
        int b = vp9Var.b();
        SessionsActivity sessionsActivity = this.d;
        i = sessionsActivity.terminateAllSessionsRow;
        if (b == i) {
            return true;
        }
        if (b >= sessionsActivity.N && b < sessionsActivity.O) {
            return true;
        }
        if (b >= sessionsActivity.P && b < sessionsActivity.Q) {
            return true;
        }
        if ((b >= sessionsActivity.J && b < sessionsActivity.K) || b == sessionsActivity.y) {
            return true;
        }
        i2 = sessionsActivity.ttlRow;
        return b == i2;
    }

    @Override // zo9
    public final int b() {
        return this.d.V;
    }

    @Override // zo9
    public final long c(int i) {
        int i2;
        int i3;
        int hash;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i == i2) {
            hash = Objects.hash(0, 0);
        } else if (i == sessionsActivity.H) {
            hash = Objects.hash(0, 1);
        } else if (i == sessionsActivity.R) {
            hash = Objects.hash(0, 2);
        } else if (i == sessionsActivity.L) {
            hash = Objects.hash(0, 3);
        } else if (i == sessionsActivity.U) {
            hash = Objects.hash(0, 4);
        } else if (i == sessionsActivity.X) {
            hash = Objects.hash(0, 5);
        } else if (i == sessionsActivity.S) {
            hash = Objects.hash(0, 6);
        } else if (i == sessionsActivity.x) {
            hash = Objects.hash(0, 7);
        } else if (i == sessionsActivity.M) {
            hash = Objects.hash(0, 8);
        } else if (i == sessionsActivity.I) {
            hash = Objects.hash(0, 9);
        } else if (i == sessionsActivity.W) {
            hash = Objects.hash(0, 10);
        } else if (i == sessionsActivity.y) {
            hash = Objects.hash(0, 11);
        } else {
            int i4 = sessionsActivity.N;
            if (i < i4 || i >= sessionsActivity.O) {
                int i5 = sessionsActivity.P;
                if (i < i5 || i >= sessionsActivity.Q) {
                    int i6 = sessionsActivity.J;
                    if (i >= i6 && i < sessionsActivity.K) {
                        TLObject tLObject = (TLObject) sessionsActivity.e.get(i - i6);
                        if (tLObject instanceof TLRPC.TL_authorization) {
                            hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_authorization) tLObject).hash));
                        } else {
                            if (tLObject instanceof TLRPC.TL_webAuthorization) {
                                hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_webAuthorization) tLObject).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    } else if (i == sessionsActivity.T) {
                        hash = Objects.hash(0, 12);
                    } else {
                        i3 = sessionsActivity.ttlRow;
                        if (i == i3) {
                            hash = Objects.hash(0, 13);
                        }
                        hash = Objects.hash(0, -1);
                    }
                } else {
                    hash = Objects.hash(3, Long.valueOf(((TL_account.TL_connectedBot) sessionsActivity.f.get(i - i5)).bot_id));
                }
            } else {
                TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i4);
                if (tLObject2 instanceof TLRPC.TL_authorization) {
                    hash = Objects.hash(1, Long.valueOf(((TLRPC.TL_authorization) tLObject2).hash));
                } else {
                    if (tLObject2 instanceof TLRPC.TL_webAuthorization) {
                        hash = Objects.hash(1, Long.valueOf(((TLRPC.TL_webAuthorization) tLObject2).hash));
                    }
                    hash = Objects.hash(0, -1);
                }
            }
        }
        return hash;
    }

    @Override // zo9
    public final int d(int i) {
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i == i2) {
            return 0;
        }
        if (i == sessionsActivity.H || i == sessionsActivity.R || i == sessionsActivity.L || i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
            return 1;
        }
        if (i == sessionsActivity.x || i == sessionsActivity.M || i == sessionsActivity.I || i == sessionsActivity.W) {
            return 2;
        }
        if (i == sessionsActivity.y) {
            return 4;
        }
        if (i >= sessionsActivity.N && i < sessionsActivity.O) {
            return 4;
        }
        if (i >= sessionsActivity.P && i < sessionsActivity.Q) {
            return 4;
        }
        if (i >= sessionsActivity.J && i < sessionsActivity.K) {
            return 4;
        }
        if (i == sessionsActivity.T) {
            return 5;
        }
        i3 = sessionsActivity.ttlRow;
        return i == i3 ? 6 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3 = vp9Var.f;
        if (i3 == 0) {
            c5c c5cVar = (c5c) vp9Var.a;
            i2 = this.d.terminateAllSessionsRow;
            if (i != i2) {
                if (i == this.d.T) {
                    int i4 = l8c.k6;
                    c5cVar.g(i4, i4);
                    c5cVar.setTag(Integer.valueOf(i4));
                    c5cVar.o(R.drawable.msg_qrcode, xo6.M0(2131753848, null), !this.d.d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = l8c.j7;
            c5cVar.g(i5, i5);
            c5cVar.setTag(Integer.valueOf(i5));
            if (this.d.w) {
                c5cVar.o(R.drawable.msg_block2, xo6.M0(2131743653, null), false);
                return;
            } else {
                c5cVar.o(R.drawable.msg_block2, xo6.M0(2131743654, null), false);
                return;
            }
        }
        if (i3 == 1) {
            s5c s5cVar = (s5c) vp9Var.a;
            s5cVar.setFixedSize(0);
            SessionsActivity sessionsActivity = this.d;
            if (i == sessionsActivity.H) {
                if (sessionsActivity.w) {
                    s5cVar.setText(xo6.M0(2131751996, null));
                    return;
                } else {
                    s5cVar.setText(xo6.M0(2131751997, null));
                    return;
                }
            }
            if (i == sessionsActivity.R) {
                if (sessionsActivity.w) {
                    s5cVar.setText(xo6.M0(2131743649, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    s5cVar.setText("");
                    return;
                } else {
                    s5cVar.setText(xo6.M0(2131745107, null));
                    return;
                }
            }
            if (i == sessionsActivity.L) {
                s5cVar.setText(xo6.M0(2131748374, null));
                return;
            } else {
                if (i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                    s5cVar.setText("");
                    s5cVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            xr5 xr5Var = (xr5) vp9Var.a;
            SessionsActivity sessionsActivity2 = this.d;
            if (i == sessionsActivity2.x) {
                xr5Var.setText(xo6.M0(2131751616, null));
                return;
            }
            if (i == sessionsActivity2.M) {
                if (sessionsActivity2.w) {
                    xr5Var.setText(xo6.M0(2131747325, null));
                    return;
                } else {
                    xr5Var.setText(xo6.M0(2131747328, null));
                    return;
                }
            }
            if (i == sessionsActivity2.I) {
                xr5Var.setText(xo6.M0(2131748375, null));
                return;
            } else {
                if (i == sessionsActivity2.W) {
                    xr5Var.setText(xo6.M0(2131743652, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = vp9Var.a;
            if (i3 == 6) {
                b7c b7cVar = (b7c) view;
                int i6 = this.d.s;
                b7cVar.c(xo6.M0(2131748911, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? xo6.G(i6 / 365, "Years", new Object[0]) : xo6.G(i6 / 7, "Weeks", new Object[0]) : xo6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            csa csaVar = (csa) view;
            SessionsActivity sessionsActivity3 = this.d;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.N;
                if (i >= i7 && i < sessionsActivity3.O) {
                    csaVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != this.d.O - 1);
                    return;
                }
                int i8 = sessionsActivity3.P;
                if (i < i8 || i >= sessionsActivity3.Q) {
                    int i9 = sessionsActivity3.J;
                    if (i < i9 || i >= sessionsActivity3.K) {
                        return;
                    }
                    csaVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != this.d.K - 1);
                    return;
                }
                int i10 = i - i8;
                ArrayList arrayList = sessionsActivity3.f;
                if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
                    return;
                }
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d.f.get(i10);
                SessionsActivity sessionsActivity4 = this.d;
                if (i != sessionsActivity4.Q - 1 && i != sessionsActivity4.O - 1) {
                    r1 = true;
                }
                csaVar.c(tL_connectedBot, r1);
                return;
            }
            TLRPC.TL_authorization tL_authorization = sessionsActivity3.h;
            if (tL_authorization == null) {
                tL_authorization = new TLRPC.TL_authorization();
                tL_authorization.flags = 1;
                tL_authorization.current = true;
                tL_authorization.platform = "Android";
                tL_authorization.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                StringBuilder sb = new StringBuilder("SDK ");
                sb.append(Build.VERSION.SDK_INT);
                tL_authorization.system_version = sb.toString();
                tL_authorization.app_name = "Telegram Android";
                tL_authorization.app_version = "";
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    tL_authorization.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    boolean z = g41.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_version);
                    sb2.append(" beta");
                    tL_authorization.app_version = sb2.toString();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                tL_authorization.country = "";
                tL_authorization.region = "";
                tL_authorization.ip = "";
            }
            csaVar.c(tL_authorization, (this.d.d.isEmpty() && this.d.e.isEmpty() && this.d.T == -1) ? false : true);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            frameLayout = new c5c(context);
        } else if (i == 1) {
            frameLayout = new s5c(context);
        } else if (i != 2) {
            SessionsActivity sessionsActivity = this.d;
            if (i == 5) {
                frameLayout = new vta(sessionsActivity, context);
            } else if (i != 6) {
                boolean z = sessionsActivity.w;
                csa csaVar = new csa(context);
                csaVar.s = new io(csaVar);
                csaVar.x = hwc.w0;
                LinearLayout linearLayout = new LinearLayout(context);
                csaVar.w = linearLayout;
                linearLayout.setOrientation(0);
                linearLayout.setWeightSum(1.0f);
                csaVar.a = z;
                int i2 = 21;
                if (z) {
                    boolean z2 = xo6.a0;
                    csaVar.addView(linearLayout, mgf.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                    le0 le0Var = new le0((h8c) null);
                    csaVar.n = le0Var;
                    le0Var.s(cn.M(10.0f));
                    yg0 yg0Var = new yg0(context);
                    csaVar.h = yg0Var;
                    yg0Var.setRoundRadius(cn.M(10.0f));
                    boolean z3 = xo6.a0;
                    csaVar.addView(yg0Var, mgf.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
                } else {
                    yg0 yg0Var2 = new yg0(context);
                    csaVar.f = yg0Var2;
                    yg0Var2.setRoundRadius(cn.M(10.0f));
                    boolean z4 = xo6.a0;
                    csaVar.addView(yg0Var2, mgf.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                    csaVar.n = new le0((h8c) null);
                    yg0 yg0Var3 = new yg0(context);
                    csaVar.h = yg0Var3;
                    yg0Var3.setRoundRadius(cn.M(10.0f));
                    boolean z5 = xo6.a0;
                    csaVar.addView(yg0Var3, mgf.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                    boolean z6 = xo6.a0;
                    csaVar.addView(linearLayout, mgf.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
                }
                TextView textView = new TextView(context);
                csaVar.b = textView;
                int i3 = l8c.A6;
                n9c.X(textView, i3, null);
                textView.setTextSize(1, !z ? 15.0f : 16.0f);
                textView.setLines(1);
                textView.setTypeface(cn.o());
                textView.setMaxLines(1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity((xo6.a0 ? 5 : 3) | 48);
                TextView textView2 = new TextView(context);
                csaVar.c = textView2;
                textView2.setTextSize(1, !z ? 12.0f : 13.0f);
                textView2.setGravity((xo6.a0 ? 3 : 5) | 48);
                if (xo6.a0) {
                    linearLayout.addView(textView2, mgf.t(-2, -1, 51, 0, 2, 0, 0));
                    linearLayout.addView(textView, mgf.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                } else {
                    linearLayout.addView(textView, mgf.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                    linearLayout.addView(textView2, mgf.t(-2, -1, 53, 0, 2, 0, 0));
                }
                if (!xo6.a0) {
                    i2 = z ? 21 : 72;
                    r7 = 21;
                } else if (z) {
                    r7 = 21;
                }
                TextView textView3 = new TextView(context);
                csaVar.d = textView3;
                n9c.X(textView3, i3, null);
                j19.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setEllipsize(truncateAt);
                textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
                float f = i2;
                float f2 = r7;
                csaVar.addView(textView3, mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
                TextView textView4 = new TextView(context);
                csaVar.e = textView4;
                n9c.X(textView4, l8c.u6, null);
                j19.x(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setGravity((xo6.a0 ? 5 : 3) | 48);
                csaVar.addView(textView4, mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
                frameLayout = csaVar;
            } else {
                frameLayout = new b7c(context);
            }
        } else {
            frameLayout = new xr5(context);
        }
        return new eo9(frameLayout);
    }
}
