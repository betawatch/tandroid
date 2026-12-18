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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class csa extends an9 {
    public final Context c;
    public final /* synthetic */ SessionsActivity d;

    public csa(SessionsActivity sessionsActivity, Context context) {
        this.d = sessionsActivity;
        this.c = context;
        C(true);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i;
        int i2;
        int b = co9Var.b();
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

    @Override // gn9
    public final int b() {
        return this.d.V;
    }

    @Override // gn9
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

    @Override // gn9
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

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3 = co9Var.f;
        if (i3 == 0) {
            b3c b3cVar = (b3c) co9Var.a;
            i2 = this.d.terminateAllSessionsRow;
            if (i != i2) {
                if (i == this.d.T) {
                    int i4 = j6c.k6;
                    b3cVar.g(i4, i4);
                    b3cVar.setTag(Integer.valueOf(i4));
                    b3cVar.o(R.drawable.msg_qrcode, on6.M0(2131753880, null), !this.d.d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = j6c.j7;
            b3cVar.g(i5, i5);
            b3cVar.setTag(Integer.valueOf(i5));
            if (this.d.w) {
                b3cVar.o(R.drawable.msg_block2, on6.M0(2131743727, null), false);
                return;
            } else {
                b3cVar.o(R.drawable.msg_block2, on6.M0(2131743728, null), false);
                return;
            }
        }
        if (i3 == 1) {
            r3c r3cVar = (r3c) co9Var.a;
            r3cVar.setFixedSize(0);
            SessionsActivity sessionsActivity = this.d;
            if (i == sessionsActivity.H) {
                if (sessionsActivity.w) {
                    r3cVar.setText(on6.M0(2131752032, null));
                    return;
                } else {
                    r3cVar.setText(on6.M0(2131752033, null));
                    return;
                }
            }
            if (i == sessionsActivity.R) {
                if (sessionsActivity.w) {
                    r3cVar.setText(on6.M0(2131743723, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    r3cVar.setText("");
                    return;
                } else {
                    r3cVar.setText(on6.M0(2131745152, null));
                    return;
                }
            }
            if (i == sessionsActivity.L) {
                r3cVar.setText(on6.M0(2131748420, null));
                return;
            } else {
                if (i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                    r3cVar.setText("");
                    r3cVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            qq5 qq5Var = (qq5) co9Var.a;
            SessionsActivity sessionsActivity2 = this.d;
            if (i == sessionsActivity2.x) {
                qq5Var.setText(on6.M0(2131751652, null));
                return;
            }
            if (i == sessionsActivity2.M) {
                if (sessionsActivity2.w) {
                    qq5Var.setText(on6.M0(2131747369, null));
                    return;
                } else {
                    qq5Var.setText(on6.M0(2131747372, null));
                    return;
                }
            }
            if (i == sessionsActivity2.I) {
                qq5Var.setText(on6.M0(2131748421, null));
                return;
            } else {
                if (i == sessionsActivity2.W) {
                    qq5Var.setText(on6.M0(2131743726, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = co9Var.a;
            if (i3 == 6) {
                z4c z4cVar = (z4c) view;
                int i6 = this.d.s;
                z4cVar.c(on6.M0(2131748957, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? on6.G(i6 / 365, "Years", new Object[0]) : on6.G(i6 / 7, "Weeks", new Object[0]) : on6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            lqa lqaVar = (lqa) view;
            SessionsActivity sessionsActivity3 = this.d;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.N;
                if (i >= i7 && i < sessionsActivity3.O) {
                    lqaVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != this.d.O - 1);
                    return;
                }
                int i8 = sessionsActivity3.P;
                if (i < i8 || i >= sessionsActivity3.Q) {
                    int i9 = sessionsActivity3.J;
                    if (i < i9 || i >= sessionsActivity3.K) {
                        return;
                    }
                    lqaVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != this.d.K - 1);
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
                lqaVar.c(tL_connectedBot, r1);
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
                    boolean z = g31.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_version);
                    sb2.append(" beta");
                    tL_authorization.app_version = sb2.toString();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                tL_authorization.country = "";
                tL_authorization.region = "";
                tL_authorization.ip = "";
            }
            lqaVar.c(tL_authorization, (this.d.d.isEmpty() && this.d.e.isEmpty() && this.d.T == -1) ? false : true);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            frameLayout = new b3c(context);
        } else if (i == 1) {
            frameLayout = new r3c(context);
        } else if (i != 2) {
            SessionsActivity sessionsActivity = this.d;
            if (i == 5) {
                frameLayout = new dsa(sessionsActivity, context);
            } else if (i != 6) {
                boolean z = sessionsActivity.w;
                lqa lqaVar = new lqa(context);
                lqaVar.s = new hn(lqaVar);
                lqaVar.x = ztc.w0;
                LinearLayout linearLayout = new LinearLayout(context);
                lqaVar.w = linearLayout;
                linearLayout.setOrientation(0);
                linearLayout.setWeightSum(1.0f);
                lqaVar.a = z;
                int i2 = 21;
                if (z) {
                    boolean z2 = on6.a0;
                    lqaVar.addView(linearLayout, zdf.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                    ld0 ld0Var = new ld0((f6c) null);
                    lqaVar.n = ld0Var;
                    ld0Var.s(cm.M(10.0f));
                    xf0 xf0Var = new xf0(context);
                    lqaVar.h = xf0Var;
                    xf0Var.setRoundRadius(cm.M(10.0f));
                    boolean z3 = on6.a0;
                    lqaVar.addView(xf0Var, zdf.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
                } else {
                    xf0 xf0Var2 = new xf0(context);
                    lqaVar.f = xf0Var2;
                    xf0Var2.setRoundRadius(cm.M(10.0f));
                    boolean z4 = on6.a0;
                    lqaVar.addView(xf0Var2, zdf.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                    lqaVar.n = new ld0((f6c) null);
                    xf0 xf0Var3 = new xf0(context);
                    lqaVar.h = xf0Var3;
                    xf0Var3.setRoundRadius(cm.M(10.0f));
                    boolean z5 = on6.a0;
                    lqaVar.addView(xf0Var3, zdf.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                    boolean z6 = on6.a0;
                    lqaVar.addView(linearLayout, zdf.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
                }
                TextView textView = new TextView(context);
                lqaVar.b = textView;
                int i3 = j6c.A6;
                m7c.X(textView, i3, null);
                textView.setTextSize(1, !z ? 15.0f : 16.0f);
                textView.setLines(1);
                textView.setTypeface(cm.o());
                textView.setMaxLines(1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity((on6.a0 ? 5 : 3) | 48);
                TextView textView2 = new TextView(context);
                lqaVar.c = textView2;
                textView2.setTextSize(1, !z ? 12.0f : 13.0f);
                textView2.setGravity((on6.a0 ? 3 : 5) | 48);
                if (on6.a0) {
                    linearLayout.addView(textView2, zdf.t(-2, -1, 51, 0, 2, 0, 0));
                    linearLayout.addView(textView, zdf.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                } else {
                    linearLayout.addView(textView, zdf.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                    linearLayout.addView(textView2, zdf.t(-2, -1, 53, 0, 2, 0, 0));
                }
                if (!on6.a0) {
                    i2 = z ? 21 : 72;
                    r7 = 21;
                } else if (z) {
                    r7 = 21;
                }
                TextView textView3 = new TextView(context);
                lqaVar.d = textView3;
                m7c.X(textView3, i3, null);
                wz8.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setEllipsize(truncateAt);
                textView3.setGravity((on6.a0 ? 5 : 3) | 48);
                float f = i2;
                float f2 = r7;
                lqaVar.addView(textView3, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
                TextView textView4 = new TextView(context);
                lqaVar.e = textView4;
                m7c.X(textView4, j6c.u6, null);
                wz8.x(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setGravity((on6.a0 ? 5 : 3) | 48);
                lqaVar.addView(textView4, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
                frameLayout = lqaVar;
            } else {
                frameLayout = new z4c(context);
            }
        } else {
            frameLayout = new qq5(context);
        }
        return new lm9(frameLayout);
    }
}
