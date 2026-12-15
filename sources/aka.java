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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aka extends zf9 {
    public final Context c;
    public final /* synthetic */ SessionsActivity d;

    public aka(SessionsActivity sessionsActivity, Context context) {
        this.d = sessionsActivity;
        this.c = context;
        C(true);
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i;
        int i2;
        int b = bh9Var.b();
        SessionsActivity sessionsActivity = this.d;
        i = sessionsActivity.terminateAllSessionsRow;
        if (b == i) {
            return true;
        }
        if (b >= sessionsActivity.K && b < sessionsActivity.L) {
            return true;
        }
        if (b >= sessionsActivity.M && b < sessionsActivity.N) {
            return true;
        }
        if ((b >= sessionsActivity.G && b < sessionsActivity.H) || b == sessionsActivity.y) {
            return true;
        }
        i2 = sessionsActivity.ttlRow;
        return b == i2;
    }

    @Override // fg9
    public final int b() {
        return this.d.S;
    }

    @Override // fg9
    public final long c(int i) {
        int i2;
        int i3;
        int hash;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i == i2) {
            hash = Objects.hash(0, 0);
        } else if (i == sessionsActivity.E) {
            hash = Objects.hash(0, 1);
        } else if (i == sessionsActivity.O) {
            hash = Objects.hash(0, 2);
        } else if (i == sessionsActivity.I) {
            hash = Objects.hash(0, 3);
        } else if (i == sessionsActivity.R) {
            hash = Objects.hash(0, 4);
        } else if (i == sessionsActivity.U) {
            hash = Objects.hash(0, 5);
        } else if (i == sessionsActivity.P) {
            hash = Objects.hash(0, 6);
        } else if (i == sessionsActivity.x) {
            hash = Objects.hash(0, 7);
        } else if (i == sessionsActivity.J) {
            hash = Objects.hash(0, 8);
        } else if (i == sessionsActivity.F) {
            hash = Objects.hash(0, 9);
        } else if (i == sessionsActivity.T) {
            hash = Objects.hash(0, 10);
        } else if (i == sessionsActivity.y) {
            hash = Objects.hash(0, 11);
        } else {
            int i4 = sessionsActivity.K;
            if (i < i4 || i >= sessionsActivity.L) {
                int i5 = sessionsActivity.M;
                if (i < i5 || i >= sessionsActivity.N) {
                    int i6 = sessionsActivity.G;
                    if (i >= i6 && i < sessionsActivity.H) {
                        TLObject tLObject = (TLObject) sessionsActivity.e.get(i - i6);
                        if (tLObject instanceof TLRPC.TL_authorization) {
                            hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_authorization) tLObject).hash));
                        } else {
                            if (tLObject instanceof TLRPC.TL_webAuthorization) {
                                hash = Objects.hash(2, Long.valueOf(((TLRPC.TL_webAuthorization) tLObject).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    } else if (i == sessionsActivity.Q) {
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

    @Override // fg9
    public final int d(int i) {
        int i2;
        int i3;
        SessionsActivity sessionsActivity = this.d;
        i2 = sessionsActivity.terminateAllSessionsRow;
        if (i == i2) {
            return 0;
        }
        if (i == sessionsActivity.E || i == sessionsActivity.O || i == sessionsActivity.I || i == sessionsActivity.R || i == sessionsActivity.U || i == sessionsActivity.P) {
            return 1;
        }
        if (i == sessionsActivity.x || i == sessionsActivity.J || i == sessionsActivity.F || i == sessionsActivity.T) {
            return 2;
        }
        if (i == sessionsActivity.y) {
            return 4;
        }
        if (i >= sessionsActivity.K && i < sessionsActivity.L) {
            return 4;
        }
        if (i >= sessionsActivity.M && i < sessionsActivity.N) {
            return 4;
        }
        if (i >= sessionsActivity.G && i < sessionsActivity.H) {
            return 4;
        }
        if (i == sessionsActivity.Q) {
            return 5;
        }
        i3 = sessionsActivity.ttlRow;
        return i == i3 ? 6 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3 = bh9Var.f;
        if (i3 == 0) {
            pub pubVar = (pub) bh9Var.a;
            i2 = this.d.terminateAllSessionsRow;
            if (i != i2) {
                if (i == this.d.Q) {
                    int i4 = vxb.k6;
                    pubVar.g(i4, i4);
                    pubVar.setTag(Integer.valueOf(i4));
                    pubVar.o(R.drawable.msg_qrcode, fi6.M0(2131753880, null), !this.d.d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = vxb.j7;
            pubVar.g(i5, i5);
            pubVar.setTag(Integer.valueOf(i5));
            if (this.d.w) {
                pubVar.o(R.drawable.msg_block2, fi6.M0(2131743763, null), false);
                return;
            } else {
                pubVar.o(R.drawable.msg_block2, fi6.M0(2131743764, null), false);
                return;
            }
        }
        if (i3 == 1) {
            fvb fvbVar = (fvb) bh9Var.a;
            fvbVar.setFixedSize(0);
            SessionsActivity sessionsActivity = this.d;
            if (i == sessionsActivity.E) {
                if (sessionsActivity.w) {
                    fvbVar.setText(fi6.M0(2131752032, null));
                    return;
                } else {
                    fvbVar.setText(fi6.M0(2131752033, null));
                    return;
                }
            }
            if (i == sessionsActivity.O) {
                if (sessionsActivity.w) {
                    fvbVar.setText(fi6.M0(2131743759, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    fvbVar.setText("");
                    return;
                } else {
                    fvbVar.setText(fi6.M0(2131745188, null));
                    return;
                }
            }
            if (i == sessionsActivity.I) {
                fvbVar.setText(fi6.M0(2131748456, null));
                return;
            } else {
                if (i == sessionsActivity.R || i == sessionsActivity.U || i == sessionsActivity.P) {
                    fvbVar.setText("");
                    fvbVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            tl5 tl5Var = (tl5) bh9Var.a;
            SessionsActivity sessionsActivity2 = this.d;
            if (i == sessionsActivity2.x) {
                tl5Var.setText(fi6.M0(2131751652, null));
                return;
            }
            if (i == sessionsActivity2.J) {
                if (sessionsActivity2.w) {
                    tl5Var.setText(fi6.M0(2131747405, null));
                    return;
                } else {
                    tl5Var.setText(fi6.M0(2131747408, null));
                    return;
                }
            }
            if (i == sessionsActivity2.F) {
                tl5Var.setText(fi6.M0(2131748457, null));
                return;
            } else {
                if (i == sessionsActivity2.T) {
                    tl5Var.setText(fi6.M0(2131743762, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = bh9Var.a;
            if (i3 == 6) {
                nwb nwbVar = (nwb) view;
                int i6 = this.d.s;
                nwbVar.c(fi6.M0(2131748993, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? fi6.G(i6 / 365, "Years", new Object[0]) : fi6.G(i6 / 7, "Weeks", new Object[0]) : fi6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            iia iiaVar = (iia) view;
            SessionsActivity sessionsActivity3 = this.d;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.K;
                if (i >= i7 && i < sessionsActivity3.L) {
                    iiaVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != this.d.L - 1);
                    return;
                }
                int i8 = sessionsActivity3.M;
                if (i < i8 || i >= sessionsActivity3.N) {
                    int i9 = sessionsActivity3.G;
                    if (i < i9 || i >= sessionsActivity3.H) {
                        return;
                    }
                    iiaVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != this.d.H - 1);
                    return;
                }
                int i10 = i - i8;
                ArrayList arrayList = sessionsActivity3.f;
                if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
                    return;
                }
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.d.f.get(i10);
                SessionsActivity sessionsActivity4 = this.d;
                if (i != sessionsActivity4.N - 1 && i != sessionsActivity4.L - 1) {
                    r1 = true;
                }
                iiaVar.c(tL_connectedBot, r1);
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
                    boolean z = o21.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_version);
                    sb2.append(" beta");
                    tL_authorization.app_version = sb2.toString();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                tL_authorization.country = "";
                tL_authorization.region = "";
                tL_authorization.ip = "";
            }
            iiaVar.c(tL_authorization, (this.d.d.isEmpty() && this.d.e.isEmpty() && this.d.Q == -1) ? false : true);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            frameLayout = new pub(context);
        } else if (i == 1) {
            frameLayout = new fvb(context);
        } else if (i != 2) {
            SessionsActivity sessionsActivity = this.d;
            if (i == 5) {
                frameLayout = new bka(sessionsActivity, context);
            } else if (i != 6) {
                boolean z = sessionsActivity.w;
                iia iiaVar = new iia(context);
                iiaVar.s = new gn(iiaVar);
                iiaVar.x = wkc.t0;
                LinearLayout linearLayout = new LinearLayout(context);
                iiaVar.w = linearLayout;
                linearLayout.setOrientation(0);
                linearLayout.setWeightSum(1.0f);
                iiaVar.a = z;
                int i2 = 21;
                if (z) {
                    boolean z2 = fi6.a0;
                    iiaVar.addView(linearLayout, x2f.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                    ad0 ad0Var = new ad0((rxb) null);
                    iiaVar.n = ad0Var;
                    ad0Var.s(bm.M(10.0f));
                    mf0 mf0Var = new mf0(context);
                    iiaVar.h = mf0Var;
                    mf0Var.setRoundRadius(bm.M(10.0f));
                    boolean z3 = fi6.a0;
                    iiaVar.addView(mf0Var, x2f.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
                } else {
                    mf0 mf0Var2 = new mf0(context);
                    iiaVar.f = mf0Var2;
                    mf0Var2.setRoundRadius(bm.M(10.0f));
                    boolean z4 = fi6.a0;
                    iiaVar.addView(mf0Var2, x2f.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                    iiaVar.n = new ad0((rxb) null);
                    mf0 mf0Var3 = new mf0(context);
                    iiaVar.h = mf0Var3;
                    mf0Var3.setRoundRadius(bm.M(10.0f));
                    boolean z5 = fi6.a0;
                    iiaVar.addView(mf0Var3, x2f.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                    boolean z6 = fi6.a0;
                    iiaVar.addView(linearLayout, x2f.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
                }
                TextView textView = new TextView(context);
                iiaVar.b = textView;
                int i3 = vxb.A6;
                xyb.X(textView, i3, null);
                textView.setTextSize(1, !z ? 15.0f : 16.0f);
                textView.setLines(1);
                textView.setTypeface(bm.o());
                textView.setMaxLines(1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity((fi6.a0 ? 5 : 3) | 48);
                TextView textView2 = new TextView(context);
                iiaVar.c = textView2;
                textView2.setTextSize(1, !z ? 12.0f : 13.0f);
                textView2.setGravity((fi6.a0 ? 3 : 5) | 48);
                if (fi6.a0) {
                    linearLayout.addView(textView2, x2f.t(-2, -1, 51, 0, 2, 0, 0));
                    linearLayout.addView(textView, x2f.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                } else {
                    linearLayout.addView(textView, x2f.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                    linearLayout.addView(textView2, x2f.t(-2, -1, 53, 0, 2, 0, 0));
                }
                if (!fi6.a0) {
                    i2 = z ? 21 : 72;
                    r7 = 21;
                } else if (z) {
                    r7 = 21;
                }
                TextView textView3 = new TextView(context);
                iiaVar.d = textView3;
                xyb.X(textView3, i3, null);
                zs8.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setEllipsize(truncateAt);
                textView3.setGravity((fi6.a0 ? 5 : 3) | 48);
                float f = i2;
                float f2 = r7;
                iiaVar.addView(textView3, x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
                TextView textView4 = new TextView(context);
                iiaVar.e = textView4;
                xyb.X(textView4, vxb.u6, null);
                zs8.x(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setGravity((fi6.a0 ? 5 : 3) | 48);
                iiaVar.addView(textView4, x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
                frameLayout = iiaVar;
            } else {
                frameLayout = new nwb(context);
            }
        } else {
            frameLayout = new tl5(context);
        }
        return new kf9(frameLayout);
    }
}
