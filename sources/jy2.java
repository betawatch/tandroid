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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class jy2 extends wm9 {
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
    public final cu6 y;
    public final int r = ztc.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public jy2(Context context, int i, boolean z, cu6 cu6Var, int i2) {
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = cu6Var;
        this.I = i2 != 0;
        this.K = i2 == 2;
    }

    @Override // jm9
    public final String F(int i) {
        if (this.J == 2 || this.M) {
            return null;
        }
        int i2 = this.w;
        int i3 = this.r;
        ArrayList arrayList = i2 == 2 ? gz2.r(i3).n0 : gz2.r(i3).l0;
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

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // wm9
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
                return gz2.r(i2).e0.size() + 2;
            }
            return 0;
        }
        int i3 = this.w;
        gz2 r = gz2.r(i2);
        if (i3 == 2) {
            hashMap = r.m0;
            arrayList = gz2.r(i2).n0;
        } else {
            hashMap = r.k0;
            arrayList = gz2.r(i2).l0;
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
            return gz2.r(i2).e0.size();
        }
        return 1;
    }

    @Override // wm9
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override // wm9
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.O;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < gz2.r(i4).e0.size()) {
            return gz2.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        gz2 r = gz2.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = gz2.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = gz2.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i >= arrayList.size()) {
                return null;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
            if (i2 < arrayList2.size()) {
                return ep7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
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
                    return ep7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                }
                return null;
            }
        } else if (i == 1) {
            if (i2 < this.H.size()) {
                return ep7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) this.H.get(i2)).user_id));
            }
            return null;
        }
        if (!this.x || i2 < 0 || i2 >= gz2.r(i4).e0.size()) {
            return null;
        }
        return gz2.r(i4).e0.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    @Override // wm9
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
        gz2 r = gz2.r(i3);
        if (i4 == 2) {
            hashMap = r.m0;
            arrayList = gz2.r(i3).n0;
        } else {
            hashMap = r.k0;
            arrayList = gz2.r(i3).l0;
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

    @Override // wm9
    public final View T(int i, View view) {
        int i2 = this.w;
        int i3 = this.r;
        gz2.r(i3);
        gz2 r = gz2.r(i3);
        ArrayList arrayList = i2 == 2 ? r.n0 : r.l0;
        View view2 = view;
        if (view == null) {
            pe6 pe6Var = new pe6(this.s);
            pe6Var.setLayoutParams(new ViewGroup.LayoutParams(cm.M(76.0f), cm.M(64.0f)));
            TextView textView = new TextView(pe6Var.getContext());
            pe6Var.a = textView;
            xv2.t(textView, 1, 22.0f);
            m7c.X(textView, j6c.v6, null);
            textView.setGravity(17);
            pe6Var.addView(textView, zdf.d(-1, -1.0f, v18.D1, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(pe6Var);
            view2 = pe6Var;
        }
        pe6 pe6Var2 = (pe6) view2;
        float f = this.Q;
        if (f > 0.0f) {
            pe6Var2.setLetterTextSize(f);
        }
        pe6Var2.setLetterProgress(this.P);
        if (this.J == 2 || this.L || this.M) {
            pe6Var2.setLetter("");
            return view2;
        }
        if (i2 != 0 && !this.I) {
            if (i < arrayList.size()) {
                pe6Var2.setLetter((String) arrayList.get(i));
                return view2;
            }
            pe6Var2.setLetter("");
            return view2;
        }
        if (i == 0) {
            pe6Var2.setLetter("");
            return view2;
        }
        int i4 = i - 1;
        if (i4 < arrayList.size()) {
            pe6Var2.setLetter((String) arrayList.get(i4));
            return view2;
        }
        pe6Var2.setLetter("");
        return view2;
    }

    @Override // wm9
    public final boolean V(int i, int i2, co9 co9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (!this.O) {
            int i3 = this.r;
            int i4 = this.w;
            gz2 r = gz2.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = gz2.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = gz2.r(i3).l0;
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

    @Override // wm9
    public final void W(int i, int i2, co9 co9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = co9Var.f;
        View view = co9Var.a;
        int i4 = 7;
        boolean z = this.I;
        int i5 = this.r;
        if (i3 == 0) {
            wtc wtcVar = (wtc) view;
            wtcVar.a0.a = false;
            if (this.J != 2 && !this.L) {
                i4 = 58;
            }
            wtcVar.b(i4, 1);
            if (this.J == 2) {
                arrayList2 = this.H;
            } else {
                int i6 = this.w;
                gz2 r = gz2.r(i5);
                if (i6 == 2) {
                    hashMap = r.m0;
                    arrayList = gz2.r(i5).n0;
                } else {
                    hashMap = r.k0;
                    arrayList = gz2.r(i5).l0;
                }
                arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - ((i6 == 0 || z) ? 1 : 0)));
            }
            TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
            wtcVar.d(X1, null, null, false);
            wtcVar.c(this.y.h(X1.id) >= 0, false);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                og5 og5Var = (og5) view;
                byte b = this.J;
                if (b == 0) {
                    og5Var.setText(on6.M0(2131751739, null));
                    return;
                } else if (b == 1) {
                    og5Var.setText(on6.M0(2131744882, null));
                    return;
                } else {
                    og5Var.setText(on6.M0(2131744883, null));
                    return;
                }
            }
            if (i3 == 4) {
                view.setPadding(0, cm.M(!this.N ? 96.0f : 25.0f), 0, cm.M(18.0f));
                return;
            }
            if (i3 != 7) {
                if (i3 == 8) {
                    d56 d56Var = (d56) view;
                    int i7 = i2 - 2;
                    if (i7 < 0 || i7 >= gz2.r(i5).e0.size()) {
                        return;
                    }
                    d56Var.a((dz2) gz2.r(i5).e0.get(i7), null);
                    return;
                }
                return;
            }
            qq5 qq5Var = (qq5) view;
            if (this.O && i2 == 1 && i == 1) {
                qq5Var.setText(on6.M0(2131748836, null));
                return;
            } else if (this.J == 1) {
                qq5Var.setText(on6.M0(2131744882, null));
                return;
            } else {
                qq5Var.setText(on6.M0(2131744883, null));
                return;
            }
        }
        b3c b3cVar = (b3c) view;
        boolean z2 = this.x;
        if (z2 || !z) {
            int i8 = j6c.A6;
            b3cVar.g(i8, i8);
        } else {
            int i9 = j6c.Rl;
            b3cVar.g(i9, i9);
        }
        if (i != 0) {
            dz2 dz2Var = (dz2) gz2.r(i5).e0.get(i2);
            String str = dz2Var.i;
            if (str != null) {
                String str2 = dz2Var.j;
                if (str2 != null) {
                    b3cVar.k(dz2Var.i + " " + dz2Var.j, false);
                    return;
                }
                if (str2 == null) {
                    b3cVar.k(str, false);
                    return;
                }
            }
            b3cVar.k(dz2Var.j, false);
            return;
        }
        if (z2) {
            if (i2 == 0) {
                b3cVar.r(on6.M0(2131748836, null), "", false, R.drawable.settings_invite, -14899731, -15431455, false);
                return;
            } else {
                if (i2 == 1) {
                    b3cVar.r(on6.M0(2131745975, null), "", false, R.drawable.settings_calls, -11154873, -14175180, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (this.K) {
                b3cVar.o(R.drawable.msg_link2, on6.M0(2131752368, null), false);
                return;
            } else {
                b3cVar.o(R.drawable.msg_link2, on6.M0(2131748795, null), false);
                return;
            }
        }
        if (i2 == 0) {
            b3cVar.r(on6.M0(2131747948, null), "", false, R.drawable.settings_group, -14899731, -15431455, false);
        } else if (i2 == 1) {
            b3cVar.r(on6.M0(2131747961, null), "", false, R.drawable.settings_channel, -11154873, -14175180, false);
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
            this.H = new ArrayList(gz2.r(i2).i0);
            long j = ztc.h(i2).n;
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
            Collections.sort(this.H, new iy2(ep7.s1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.s;
        if (i == 0) {
            wtc wtcVar = new wtc(context, 58, 1, false);
            wtcVar.setCallCellStyle(58);
            view = wtcVar;
        } else if (i == 1) {
            view = new b3c(context);
        } else if (i == 2) {
            view = new og5(context, null);
        } else if (i == 3) {
            View wu3Var = new wu3(context, null);
            wu3Var.setPadding(cm.M(on6.a0 ? 28.0f : 72.0f), cm.M(8.0f), cm.M(on6.a0 ? 72.0f : 28.0f), cm.M(8.0f));
            view = wu3Var;
        } else if (i == 4) {
            FrameLayout gfaVar = new gfa(this, context, viewGroup, (byte) 10);
            gfaVar.addView(new hz2(context), zdf.e(-1, -2, 17));
            gfaVar.setLayoutParams(new on9(-1, -2));
            gfaVar.setTag(-33024);
            view = gfaVar;
        } else if (i == 7) {
            view = new qq5(this.s, j6c.F6, 21, 14, 5, false, false, null);
        } else if (i == 8) {
            view = new d56(context, false);
        } else if (i != 9) {
            view = new aua(context, (le9) null);
        } else {
            View q92Var = new q92(context, (byte) 5);
            q92Var.setId(9);
            q92Var.setTag(-33024);
            view = q92Var;
        }
        return new lm9(view);
    }
}
