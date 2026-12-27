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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mta extends no9 {
    public final Context c;
    public final /* synthetic */ SessionsActivity d;

    public mta(SessionsActivity sessionsActivity, Context context) {
        this.d = sessionsActivity;
        this.c = context;
        C(true);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i;
        int i2;
        int b = pp9Var.b();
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

    @Override // to9
    public final int b() {
        return this.d.V;
    }

    @Override // to9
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

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3 = pp9Var.f;
        if (i3 == 0) {
            hod hodVar = (hod) pp9Var.a;
            i2 = this.d.terminateAllSessionsRow;
            if (i != i2) {
                if (i == this.d.T) {
                    int i4 = ord.k6;
                    hodVar.g(i4, i4);
                    hodVar.setTag(Integer.valueOf(i4));
                    hodVar.o(R.drawable.msg_qrcode, qo6.M0(2131753848, null), !this.d.d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = ord.j7;
            hodVar.g(i5, i5);
            hodVar.setTag(Integer.valueOf(i5));
            if (this.d.w) {
                hodVar.o(R.drawable.msg_block2, qo6.M0(2131743656, null), false);
                return;
            } else {
                hodVar.o(R.drawable.msg_block2, qo6.M0(2131743657, null), false);
                return;
            }
        }
        if (i3 == 1) {
            xod xodVar = (xod) pp9Var.a;
            xodVar.setFixedSize(0);
            SessionsActivity sessionsActivity = this.d;
            if (i == sessionsActivity.H) {
                if (sessionsActivity.w) {
                    xodVar.setText(qo6.M0(2131751996, null));
                    return;
                } else {
                    xodVar.setText(qo6.M0(2131751997, null));
                    return;
                }
            }
            if (i == sessionsActivity.R) {
                if (sessionsActivity.w) {
                    xodVar.setText(qo6.M0(2131743652, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    xodVar.setText("");
                    return;
                } else {
                    xodVar.setText(qo6.M0(2131745110, null));
                    return;
                }
            }
            if (i == sessionsActivity.L) {
                xodVar.setText(qo6.M0(2131748377, null));
                return;
            } else {
                if (i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                    xodVar.setText("");
                    xodVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            or5 or5Var = (or5) pp9Var.a;
            SessionsActivity sessionsActivity2 = this.d;
            if (i == sessionsActivity2.x) {
                or5Var.setText(qo6.M0(2131751616, null));
                return;
            }
            if (i == sessionsActivity2.M) {
                if (sessionsActivity2.w) {
                    or5Var.setText(qo6.M0(2131747328, null));
                    return;
                } else {
                    or5Var.setText(qo6.M0(2131747331, null));
                    return;
                }
            }
            if (i == sessionsActivity2.I) {
                or5Var.setText(qo6.M0(2131748378, null));
                return;
            } else {
                if (i == sessionsActivity2.W) {
                    or5Var.setText(qo6.M0(2131743655, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = pp9Var.a;
            if (i3 == 6) {
                fqd fqdVar = (fqd) view;
                int i6 = this.d.s;
                fqdVar.c(qo6.M0(2131748914, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? qo6.G(i6 / 365, "Years", new Object[0]) : qo6.G(i6 / 7, "Weeks", new Object[0]) : qo6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            ura uraVar = (ura) view;
            SessionsActivity sessionsActivity3 = this.d;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.N;
                if (i >= i7 && i < sessionsActivity3.O) {
                    uraVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != this.d.O - 1);
                    return;
                }
                int i8 = sessionsActivity3.P;
                if (i < i8 || i >= sessionsActivity3.Q) {
                    int i9 = sessionsActivity3.J;
                    if (i < i9 || i >= sessionsActivity3.K) {
                        return;
                    }
                    uraVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != this.d.K - 1);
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
                uraVar.c(tL_connectedBot, r1);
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
                    boolean z = a41.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_version);
                    sb2.append(" beta");
                    tL_authorization.app_version = sb2.toString();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                tL_authorization.country = "";
                tL_authorization.region = "";
                tL_authorization.ip = "";
            }
            uraVar.c(tL_authorization, (this.d.d.isEmpty() && this.d.e.isEmpty() && this.d.T == -1) ? false : true);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            frameLayout = new hod(context);
        } else if (i == 1) {
            frameLayout = new xod(context);
        } else if (i != 2) {
            SessionsActivity sessionsActivity = this.d;
            if (i == 5) {
                frameLayout = new ota(sessionsActivity, context);
            } else if (i != 6) {
                boolean z = sessionsActivity.w;
                ura uraVar = new ura(context);
                uraVar.s = new go(uraVar);
                uraVar.x = mfe.w0;
                LinearLayout linearLayout = new LinearLayout(context);
                uraVar.w = linearLayout;
                linearLayout.setOrientation(0);
                linearLayout.setWeightSum(1.0f);
                uraVar.a = z;
                int i2 = 21;
                if (z) {
                    boolean z2 = qo6.a0;
                    uraVar.addView(linearLayout, tzg.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                    je0 je0Var = new je0((krd) null);
                    uraVar.n = je0Var;
                    je0Var.s(an.M(10.0f));
                    vg0 vg0Var = new vg0(context);
                    uraVar.h = vg0Var;
                    vg0Var.setRoundRadius(an.M(10.0f));
                    boolean z3 = qo6.a0;
                    uraVar.addView(vg0Var, tzg.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
                } else {
                    vg0 vg0Var2 = new vg0(context);
                    uraVar.f = vg0Var2;
                    vg0Var2.setRoundRadius(an.M(10.0f));
                    boolean z4 = qo6.a0;
                    uraVar.addView(vg0Var2, tzg.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                    uraVar.n = new je0((krd) null);
                    vg0 vg0Var3 = new vg0(context);
                    uraVar.h = vg0Var3;
                    vg0Var3.setRoundRadius(an.M(10.0f));
                    boolean z5 = qo6.a0;
                    uraVar.addView(vg0Var3, tzg.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                    boolean z6 = qo6.a0;
                    uraVar.addView(linearLayout, tzg.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
                }
                TextView textView = new TextView(context);
                uraVar.b = textView;
                int i3 = ord.A6;
                qsd.X(textView, i3, null);
                textView.setTextSize(1, !z ? 15.0f : 16.0f);
                textView.setLines(1);
                textView.setTypeface(an.o());
                textView.setMaxLines(1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity((qo6.a0 ? 5 : 3) | 48);
                TextView textView2 = new TextView(context);
                uraVar.c = textView2;
                textView2.setTextSize(1, !z ? 12.0f : 13.0f);
                textView2.setGravity((qo6.a0 ? 3 : 5) | 48);
                if (qo6.a0) {
                    linearLayout.addView(textView2, tzg.t(-2, -1, 51, 0, 2, 0, 0));
                    linearLayout.addView(textView, tzg.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                } else {
                    linearLayout.addView(textView, tzg.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                    linearLayout.addView(textView2, tzg.t(-2, -1, 53, 0, 2, 0, 0));
                }
                if (!qo6.a0) {
                    i2 = z ? 21 : 72;
                    r7 = 21;
                } else if (z) {
                    r7 = 21;
                }
                TextView textView3 = new TextView(context);
                uraVar.d = textView3;
                qsd.X(textView3, i3, null);
                g19.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setEllipsize(truncateAt);
                textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
                float f = i2;
                float f2 = r7;
                uraVar.addView(textView3, tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
                TextView textView4 = new TextView(context);
                uraVar.e = textView4;
                qsd.X(textView4, ord.u6, null);
                g19.x(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setGravity((qo6.a0 ? 5 : 3) | 48);
                uraVar.addView(textView4, tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
                frameLayout = uraVar;
            } else {
                frameLayout = new fqd(context);
            }
        } else {
            frameLayout = new or5(context);
        }
        return new yn9(frameLayout);
    }
}
