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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class msa extends on9 {
    public final Context c;
    public final /* synthetic */ SessionsActivity d;

    public msa(SessionsActivity sessionsActivity, Context context) {
        this.d = sessionsActivity;
        this.c = context;
        C(true);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i;
        int i2;
        int b = qo9Var.b();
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

    @Override // un9
    public final int b() {
        return this.d.V;
    }

    @Override // un9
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

    @Override // un9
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        int i3 = qo9Var.f;
        if (i3 == 0) {
            ymd ymdVar = (ymd) qo9Var.a;
            i2 = this.d.terminateAllSessionsRow;
            if (i != i2) {
                if (i == this.d.T) {
                    int i4 = fqd.k6;
                    ymdVar.g(i4, i4);
                    ymdVar.setTag(Integer.valueOf(i4));
                    ymdVar.o(R.drawable.msg_qrcode, oo6.M0(2131753848, null), !this.d.d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = fqd.j7;
            ymdVar.g(i5, i5);
            ymdVar.setTag(Integer.valueOf(i5));
            if (this.d.w) {
                ymdVar.o(R.drawable.msg_block2, oo6.M0(2131743656, null), false);
                return;
            } else {
                ymdVar.o(R.drawable.msg_block2, oo6.M0(2131743657, null), false);
                return;
            }
        }
        if (i3 == 1) {
            ond ondVar = (ond) qo9Var.a;
            ondVar.setFixedSize(0);
            SessionsActivity sessionsActivity = this.d;
            if (i == sessionsActivity.H) {
                if (sessionsActivity.w) {
                    ondVar.setText(oo6.M0(2131751996, null));
                    return;
                } else {
                    ondVar.setText(oo6.M0(2131751997, null));
                    return;
                }
            }
            if (i == sessionsActivity.R) {
                if (sessionsActivity.w) {
                    ondVar.setText(oo6.M0(2131743652, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    ondVar.setText("");
                    return;
                } else {
                    ondVar.setText(oo6.M0(2131745110, null));
                    return;
                }
            }
            if (i == sessionsActivity.L) {
                ondVar.setText(oo6.M0(2131748377, null));
                return;
            } else {
                if (i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                    ondVar.setText("");
                    ondVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            mr5 mr5Var = (mr5) qo9Var.a;
            SessionsActivity sessionsActivity2 = this.d;
            if (i == sessionsActivity2.x) {
                mr5Var.setText(oo6.M0(2131751616, null));
                return;
            }
            if (i == sessionsActivity2.M) {
                if (sessionsActivity2.w) {
                    mr5Var.setText(oo6.M0(2131747328, null));
                    return;
                } else {
                    mr5Var.setText(oo6.M0(2131747331, null));
                    return;
                }
            }
            if (i == sessionsActivity2.I) {
                mr5Var.setText(oo6.M0(2131748378, null));
                return;
            } else {
                if (i == sessionsActivity2.W) {
                    mr5Var.setText(oo6.M0(2131743655, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = qo9Var.a;
            if (i3 == 6) {
                wod wodVar = (wod) view;
                int i6 = this.d.s;
                wodVar.c(oo6.M0(2131748914, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? oo6.G(i6 / 365, "Years", new Object[0]) : oo6.G(i6 / 7, "Weeks", new Object[0]) : oo6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            vqa vqaVar = (vqa) view;
            SessionsActivity sessionsActivity3 = this.d;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.N;
                if (i >= i7 && i < sessionsActivity3.O) {
                    vqaVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != this.d.O - 1);
                    return;
                }
                int i8 = sessionsActivity3.P;
                if (i < i8 || i >= sessionsActivity3.Q) {
                    int i9 = sessionsActivity3.J;
                    if (i < i9 || i >= sessionsActivity3.K) {
                        return;
                    }
                    vqaVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != this.d.K - 1);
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
                vqaVar.c(tL_connectedBot, r1);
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
                    boolean z = z31.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_version);
                    sb2.append(" beta");
                    tL_authorization.app_version = sb2.toString();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                tL_authorization.country = "";
                tL_authorization.region = "";
                tL_authorization.ip = "";
            }
            vqaVar.c(tL_authorization, (this.d.d.isEmpty() && this.d.e.isEmpty() && this.d.T == -1) ? false : true);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            frameLayout = new ymd(context);
        } else if (i == 1) {
            frameLayout = new ond(context);
        } else if (i != 2) {
            SessionsActivity sessionsActivity = this.d;
            if (i == 5) {
                frameLayout = new osa(sessionsActivity, context);
            } else if (i != 6) {
                boolean z = sessionsActivity.w;
                vqa vqaVar = new vqa(context);
                vqaVar.s = new go(vqaVar);
                vqaVar.x = aee.w0;
                LinearLayout linearLayout = new LinearLayout(context);
                vqaVar.w = linearLayout;
                linearLayout.setOrientation(0);
                linearLayout.setWeightSum(1.0f);
                vqaVar.a = z;
                int i2 = 21;
                if (z) {
                    boolean z2 = oo6.a0;
                    vqaVar.addView(linearLayout, hyg.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                    je0 je0Var = new je0((bqd) null);
                    vqaVar.n = je0Var;
                    je0Var.s(an.M(10.0f));
                    vg0 vg0Var = new vg0(context);
                    vqaVar.h = vg0Var;
                    vg0Var.setRoundRadius(an.M(10.0f));
                    boolean z3 = oo6.a0;
                    vqaVar.addView(vg0Var, hyg.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
                } else {
                    vg0 vg0Var2 = new vg0(context);
                    vqaVar.f = vg0Var2;
                    vg0Var2.setRoundRadius(an.M(10.0f));
                    boolean z4 = oo6.a0;
                    vqaVar.addView(vg0Var2, hyg.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                    vqaVar.n = new je0((bqd) null);
                    vg0 vg0Var3 = new vg0(context);
                    vqaVar.h = vg0Var3;
                    vg0Var3.setRoundRadius(an.M(10.0f));
                    boolean z5 = oo6.a0;
                    vqaVar.addView(vg0Var3, hyg.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                    boolean z6 = oo6.a0;
                    vqaVar.addView(linearLayout, hyg.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
                }
                TextView textView = new TextView(context);
                vqaVar.b = textView;
                int i3 = fqd.A6;
                hrd.X(textView, i3, null);
                textView.setTextSize(1, !z ? 15.0f : 16.0f);
                textView.setLines(1);
                textView.setTypeface(an.o());
                textView.setMaxLines(1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity((oo6.a0 ? 5 : 3) | 48);
                TextView textView2 = new TextView(context);
                vqaVar.c = textView2;
                textView2.setTextSize(1, !z ? 12.0f : 13.0f);
                textView2.setGravity((oo6.a0 ? 3 : 5) | 48);
                if (oo6.a0) {
                    linearLayout.addView(textView2, hyg.t(-2, -1, 51, 0, 2, 0, 0));
                    linearLayout.addView(textView, hyg.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                } else {
                    linearLayout.addView(textView, hyg.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                    linearLayout.addView(textView2, hyg.t(-2, -1, 53, 0, 2, 0, 0));
                }
                if (!oo6.a0) {
                    i2 = z ? 21 : 72;
                    r7 = 21;
                } else if (z) {
                    r7 = 21;
                }
                TextView textView3 = new TextView(context);
                vqaVar.d = textView3;
                hrd.X(textView3, i3, null);
                g09.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
                textView3.setSingleLine(true);
                textView3.setEllipsize(truncateAt);
                textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
                float f = i2;
                float f2 = r7;
                vqaVar.addView(textView3, hyg.d(-1, -2.0f, (oo6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
                TextView textView4 = new TextView(context);
                vqaVar.e = textView4;
                hrd.X(textView4, fqd.u6, null);
                g09.x(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setGravity((oo6.a0 ? 5 : 3) | 48);
                vqaVar.addView(textView4, hyg.d(-1, -2.0f, (oo6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
                frameLayout = vqaVar;
            } else {
                frameLayout = new wod(context);
            }
        } else {
            frameLayout = new mr5(context);
        }
        return new zm9(frameLayout);
    }
}
