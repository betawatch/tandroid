// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ez2 extends jo9 {
    public ArrayList H;
    public final boolean I;
    public byte J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public float Q;
    public final Context s;
    public final int w;
    public final boolean x;
    public final fv6 y;
    public final int r = mfe.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public ez2(Context context, int i, boolean z, fv6 fv6Var, int i2) {
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = fv6Var;
        this.I = i2 != 0;
        this.K = i2 == 2;
    }

    @Override // wn9
    public final String F(int i) {
        if (this.J == 2 || this.M) {
            return null;
        }
        int i2 = this.w;
        int i3 = this.r;
        ArrayList arrayList = i2 == 2 ? b03.r(i3).n0 : b03.r(i3).l0;
        int S = S(i);
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        if (i2 == 0 || this.I) {
            if (S <= 0 || S > arrayList.size()) {
                return null;
            }
            return (String) arrayList.get(S - 1);
        }
        if (S < 0 || S >= arrayList.size()) {
            return null;
        }
        return (String) arrayList.get(S);
    }

    @Override // wn9
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // jo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int M(int i) {
        HashMap hashMap;
        ArrayList arrayList;
        boolean z = this.O;
        int i2 = this.r;
        if (z) {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return b03.r(i2).e0.size() + 2;
            }
            return 0;
        }
        int i3 = this.w;
        b03 r = b03.r(i2);
        if (i3 == 2) {
            hashMap = r.m0;
            arrayList = b03.r(i2).n0;
        } else {
            hashMap = r.k0;
            arrayList = b03.r(i2).l0;
        }
        boolean z2 = this.I;
        boolean z3 = this.x;
        if (i3 != 0 && !z2) {
            if (!this.M) {
                if (i < arrayList.size()) {
                    int size = ((ArrayList) hashMap.get(arrayList.get(i))).size();
                    return (i != arrayList.size() - 1 || z3) ? size + 1 : size;
                }
                if (z3) {
                }
            }
            return 1;
        }
        boolean z4 = this.M;
        if (i == 0) {
            if (z4) {
                return 2;
            }
            return z2 ? 3 : 4;
        }
        if (!z4) {
            if (this.J != 2) {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    int size2 = ((ArrayList) hashMap.get(arrayList.get(i4))).size();
                    arrayList.size();
                    return size2;
                }
            } else if (i == 1) {
                if (this.H.isEmpty()) {
                    return 0;
                }
                return this.H.size();
            }
            if (z3) {
                return 0;
            }
            return b03.r(i2).e0.size();
        }
        return 1;
    }

    @Override // jo9
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override // jo9
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.O;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < b03.r(i4).e0.size()) {
            return b03.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        b03 r = b03.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = b03.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = b03.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i >= arrayList.size()) {
                return null;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
            if (i2 < arrayList2.size()) {
                return kq7.w1(i4).b2(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
            }
            return null;
        }
        if (i == 0) {
            return null;
        }
        if (this.J != 2) {
            int i6 = i - 1;
            if (i6 < arrayList.size()) {
                ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                if (i2 < arrayList3.size()) {
                    return kq7.w1(i4).b2(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                }
                return null;
            }
        } else if (i == 1) {
            if (i2 < this.H.size()) {
                return kq7.w1(i4).b2(Long.valueOf(((TLRPC.TL_contact) this.H.get(i2)).user_id));
            }
            return null;
        }
        if (!this.x || i2 < 0 || i2 >= b03.r(i4).e0.size()) {
            return null;
        }
        return b03.r(i4).e0.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    @Override // jo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int P(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.O) {
            if (i == 0) {
                return 4;
            }
            if (i != 1) {
                return 8;
            }
            if (i2 != 0) {
                return i2 != 1 ? 8 : 7;
            }
            return 5;
        }
        int i3 = this.r;
        int i4 = this.w;
        b03 r = b03.r(i3);
        if (i4 == 2) {
            hashMap = r.m0;
            arrayList = b03.r(i3).n0;
        } else {
            hashMap = r.k0;
            arrayList = b03.r(i3).l0;
        }
        boolean z = this.I;
        if (i4 == 0 || z) {
            if (i == 0) {
                if (z) {
                    if (i2 == 1) {
                        return 5;
                    }
                    if (i2 == 2) {
                        byte b = this.J;
                        return (b == 1 || b == 2) ? 7 : 2;
                    }
                } else if (this.x) {
                    if (i2 >= 2) {
                        if (i2 == 2) {
                            return 5;
                        }
                        if (i2 == 3) {
                            if (this.M) {
                                return 5;
                            }
                            byte b2 = this.J;
                            if (b2 == 1 || b2 == 2) {
                                return 7;
                            }
                        }
                    }
                } else {
                    if (i2 == 2) {
                        return 5;
                    }
                    if (i2 == 3) {
                        if (this.M) {
                            return 5;
                        }
                        byte b3 = this.J;
                        if (b3 == 1 || b3 == 2) {
                            return 7;
                        }
                    }
                }
            } else {
                if (this.M) {
                    return 4;
                }
                if (this.J != 2) {
                    int i5 = i - 1;
                    if (i5 < arrayList.size()) {
                        if (i2 < ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                            return 0;
                        }
                    }
                } else if (i == 1) {
                    if (i2 < this.H.size()) {
                        return 0;
                    }
                }
            }
            return 1;
        }
        if (this.M) {
            return 4;
        }
        if (i2 < ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
            return 0;
        }
        return 3;
    }

    @Override // jo9
    public final View T(int i, View view) {
        int i2 = this.w;
        int i3 = this.r;
        b03.r(i3);
        b03 r = b03.r(i3);
        ArrayList arrayList = i2 == 2 ? r.n0 : r.l0;
        View view2 = view;
        if (view == null) {
            qf6 qf6Var = new qf6(this.s);
            qf6Var.setLayoutParams(new ViewGroup.LayoutParams(an.M(76.0f), an.M(64.0f)));
            TextView textView = new TextView(qf6Var.getContext());
            qf6Var.a = textView;
            sw2.t(textView, 1, 22.0f);
            qsd.X(textView, ord.v6, null);
            textView.setGravity(17);
            qf6Var.addView(textView, tzg.d(-1, -1.0f, e38.D1, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(qf6Var);
            view2 = qf6Var;
        }
        qf6 qf6Var2 = (qf6) view2;
        float f = this.Q;
        if (f > 0.0f) {
            qf6Var2.setLetterTextSize(f);
        }
        qf6Var2.setLetterProgress(this.P);
        if (this.J == 2 || this.L || this.M) {
            qf6Var2.setLetter("");
            return view2;
        }
        if (i2 != 0 && !this.I) {
            if (i < arrayList.size()) {
                qf6Var2.setLetter((String) arrayList.get(i));
                return view2;
            }
            qf6Var2.setLetter("");
            return view2;
        }
        if (i == 0) {
            qf6Var2.setLetter("");
            return view2;
        }
        int i4 = i - 1;
        if (i4 < arrayList.size()) {
            qf6Var2.setLetter((String) arrayList.get(i4));
            return view2;
        }
        qf6Var2.setLetter("");
        return view2;
    }

    @Override // jo9
    public final boolean V(int i, int i2, pp9 pp9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (!this.O) {
            int i3 = this.r;
            int i4 = this.w;
            b03 r = b03.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = b03.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = b03.r(i3).l0;
            }
            boolean z = this.I;
            if (i4 == 0 || z) {
                if (i == 0) {
                    if (z) {
                        if (i2 >= 1) {
                            return false;
                        }
                    } else if (this.x) {
                        if (i2 >= 2) {
                            return false;
                        }
                    } else if (i2 >= 3) {
                        return false;
                    }
                } else {
                    if (this.M) {
                        return false;
                    }
                    if (this.J != 2) {
                        int i5 = i - 1;
                        if (i5 < arrayList.size() && i2 >= ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                            return false;
                        }
                    } else if (i == 1 && i2 >= this.H.size()) {
                        return false;
                    }
                }
            } else if (this.M || i2 >= ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
                return false;
            }
        } else if (i != 1 || i2 <= 1) {
            return false;
        }
        return true;
    }

    @Override // jo9
    public final void W(int i, int i2, pp9 pp9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        int i4 = 7;
        boolean z = this.I;
        int i5 = this.r;
        if (i3 == 0) {
            jfe jfeVar = (jfe) view;
            jfeVar.a0.a = false;
            if (this.J != 2 && !this.L) {
                i4 = 58;
            }
            jfeVar.b(i4, 1);
            if (this.J == 2) {
                arrayList2 = this.H;
            } else {
                int i6 = this.w;
                b03 r = b03.r(i5);
                if (i6 == 2) {
                    hashMap = r.m0;
                    arrayList = b03.r(i5).n0;
                } else {
                    hashMap = r.k0;
                    arrayList = b03.r(i5).l0;
                }
                arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - ((i6 == 0 || z) ? 1 : 0)));
            }
            TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
            jfeVar.d(b2, null, null, false);
            jfeVar.c(this.y.h(b2.id) >= 0, false);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                mh5 mh5Var = (mh5) view;
                byte b = this.J;
                if (b == 0) {
                    mh5Var.setText(qo6.M0(2131751703, null));
                    return;
                } else if (b == 1) {
                    mh5Var.setText(qo6.M0(2131744811, null));
                    return;
                } else {
                    mh5Var.setText(qo6.M0(2131744812, null));
                    return;
                }
            }
            if (i3 == 4) {
                view.setPadding(0, an.M(!this.N ? 96.0f : 25.0f), 0, an.M(18.0f));
                return;
            }
            if (i3 != 7) {
                if (i3 == 8) {
                    d66 d66Var = (d66) view;
                    int i7 = i2 - 2;
                    if (i7 < 0 || i7 >= b03.r(i5).e0.size()) {
                        return;
                    }
                    d66Var.a((yz2) b03.r(i5).e0.get(i7), null);
                    return;
                }
                return;
            }
            or5 or5Var = (or5) view;
            if (this.O && i2 == 1 && i == 1) {
                or5Var.setText(qo6.M0(2131748793, null));
                return;
            } else if (this.J == 1) {
                or5Var.setText(qo6.M0(2131744811, null));
                return;
            } else {
                or5Var.setText(qo6.M0(2131744812, null));
                return;
            }
        }
        hod hodVar = (hod) view;
        boolean z2 = this.x;
        if (z2 || !z) {
            int i8 = ord.A6;
            hodVar.g(i8, i8);
        } else {
            int i9 = ord.Rl;
            hodVar.g(i9, i9);
        }
        if (i != 0) {
            yz2 yz2Var = (yz2) b03.r(i5).e0.get(i2);
            String str = yz2Var.i;
            if (str != null) {
                String str2 = yz2Var.j;
                if (str2 != null) {
                    hodVar.k(yz2Var.i + " " + yz2Var.j, false);
                    return;
                }
                if (str2 == null) {
                    hodVar.k(str, false);
                    return;
                }
            }
            hodVar.k(yz2Var.j, false);
            return;
        }
        if (z2) {
            if (i2 == 0) {
                hodVar.r(qo6.M0(2131748793, null), "", false, R.drawable.settings_invite, -14899731, -15431455, false);
                return;
            } else {
                if (i2 == 1) {
                    hodVar.r(qo6.M0(2131745933, null), "", false, R.drawable.settings_calls, -11154873, -14175180, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (this.K) {
                hodVar.o(R.drawable.msg_link2, qo6.M0(2131752333, null), false);
                return;
            } else {
                hodVar.o(R.drawable.msg_link2, qo6.M0(2131748752, null), false);
                return;
            }
        }
        if (i2 == 0) {
            hodVar.r(qo6.M0(2131747907, null), "", false, R.drawable.settings_group, -14899731, -15431455, false);
        } else if (i2 == 1) {
            hodVar.r(qo6.M0(2131747920, null), "", false, R.drawable.settings_channel, -11154873, -14175180, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(int i, boolean z) {
        this.J = i;
        if (i != 2) {
            f();
            return;
        }
        if (this.H == null || z) {
            int i2 = this.r;
            this.H = new ArrayList(b03.r(i2).i0);
            long j = mfe.h(i2).n;
            int size = this.H.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (((TLRPC.TL_contact) this.H.get(i3)).user_id == j) {
                    this.H.remove(i3);
                    break;
                }
                i3++;
            }
        }
        Z();
    }

    public final void Z() {
        int i = this.r;
        if (this.H == null) {
            return;
        }
        try {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            Collections.sort(this.H, new dz2(kq7.w1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.s;
        if (i == 0) {
            jfe jfeVar = new jfe(context, 58, 1, false);
            jfeVar.setCallCellStyle(58);
            view = jfeVar;
        } else if (i == 1) {
            view = new hod(context);
        } else if (i == 2) {
            view = new mh5(context, null);
        } else if (i == 3) {
            View xv3Var = new xv3(context, null);
            xv3Var.setPadding(an.M(qo6.a0 ? 28.0f : 72.0f), an.M(8.0f), an.M(qo6.a0 ? 72.0f : 28.0f), an.M(8.0f));
            view = xv3Var;
        } else if (i == 4) {
            FrameLayout pgaVar = new pga(this, context, viewGroup, (byte) 10);
            pgaVar.addView(new c03(context), tzg.e(-1, -2, 17));
            pgaVar.setLayoutParams(new bp9(-1, -2));
            pgaVar.setTag(-33024);
            view = pgaVar;
        } else if (i == 7) {
            view = new or5(this.s, ord.F6, 21, 14, 5, false, false, null);
        } else if (i == 8) {
            view = new d66(context, false);
        } else if (i != 9) {
            view = new iva(context, (de9) null);
        } else {
            View ga2Var = new ga2(context, (byte) 5);
            ga2Var.setId(9);
            ga2Var.setTag(-33024);
            view = ga2Var;
        }
        return new yn9(view);
    }
}
