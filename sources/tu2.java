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
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tu2 extends mb9 {
    public ArrayList H;
    public final boolean I;
    public byte J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public float Q;
    public final /* synthetic */ ContactsActivity S;
    public final Context s;
    public final int w;
    public final boolean x;
    public final bm6 y;
    public final int r = zhf.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public tu2(ContactsActivity contactsActivity, Context context, int i, boolean z, bm6 bm6Var, int i2) {
        this.S = contactsActivity;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = bm6Var;
        this.I = i2 != 0;
        this.K = i2 == 2;
    }

    @Override // za9
    public final String F(int i) {
        if (this.J == 2 || this.M) {
            return null;
        }
        int i2 = this.w;
        int i3 = this.r;
        ArrayList arrayList = i2 == 2 ? uv2.r(i3).n0 : uv2.r(i3).l0;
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

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // mb9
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
                return uv2.r(i2).e0.size() + 2;
            }
            return 0;
        }
        int i3 = this.w;
        uv2 r = uv2.r(i2);
        if (i3 == 2) {
            hashMap = r.m0;
            arrayList = uv2.r(i2).n0;
        } else {
            hashMap = r.k0;
            arrayList = uv2.r(i2).l0;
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
            return uv2.r(i2).e0.size();
        }
        return 1;
    }

    @Override // mb9
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override // mb9
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.O;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < uv2.r(i4).e0.size()) {
            return uv2.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        uv2 r = uv2.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = uv2.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = uv2.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i >= arrayList.size()) {
                return null;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
            if (i2 < arrayList2.size()) {
                return gg7.w1(i4).b2(Long.valueOf(((jub) arrayList2.get(i2)).user_id));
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
                    return gg7.w1(i4).b2(Long.valueOf(((jub) arrayList3.get(i2)).user_id));
                }
                return null;
            }
        } else if (i == 1) {
            if (i2 < this.H.size()) {
                return gg7.w1(i4).b2(Long.valueOf(((jub) this.H.get(i2)).user_id));
            }
            return null;
        }
        if (!this.x || i2 < 0 || i2 >= uv2.r(i4).e0.size()) {
            return null;
        }
        return uv2.r(i4).e0.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    @Override // mb9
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
        uv2 r = uv2.r(i3);
        if (i4 == 2) {
            hashMap = r.m0;
            arrayList = uv2.r(i3).n0;
        } else {
            hashMap = r.k0;
            arrayList = uv2.r(i3).l0;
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // mb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        woa woaVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? uv2.r(i).n0 : uv2.r(i).l0).size();
            if (size == 0) {
                this.M = true;
            }
            if (i2 == 0) {
                size++;
            }
            z = this.I;
            if (z) {
                size++;
            }
            boolean isEmpty = uv2.r(i).e0.isEmpty();
            this.N = !isEmpty;
            z2 = !this.M && this.x && !z && i2 == 0;
            this.O = z2;
            if (z2) {
                i3 = size;
            } else if (isEmpty) {
                i3 = 1;
            }
            ContactsActivity contactsActivity = this.S;
            contactsActivity.l0();
            woaVar = contactsActivity.n;
            if (woaVar != null) {
                tu2 tu2Var = contactsActivity.b;
                if (tu2Var != null && !tu2Var.M) {
                    z3 = true;
                }
                woaVar.Z(z3, true);
            }
            contactsActivity.m0();
            return i3;
        }
        this.M = this.H.isEmpty();
        size = 1;
        if (i2 == 0) {
        }
        z = this.I;
        if (z) {
        }
        boolean isEmpty2 = uv2.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.l0();
        woaVar = contactsActivity2.n;
        if (woaVar != null) {
        }
        contactsActivity2.m0();
        return i3;
    }

    @Override // mb9
    public final View T(int i, View view) {
        int i2 = this.w;
        int i3 = this.r;
        uv2.r(i3);
        uv2 r = uv2.r(i3);
        ArrayList arrayList = i2 == 2 ? r.n0 : r.l0;
        View view2 = view;
        if (view == null) {
            h66 h66Var = new h66(this.s);
            h66Var.setLayoutParams(new ViewGroup.LayoutParams(pm.M(76.0f), pm.M(64.0f)));
            TextView textView = new TextView(h66Var.getContext());
            h66Var.a = textView;
            os2.t(textView, 1, 22.0f);
            bwe.X(textView, ave.v6, null);
            textView.setGravity(17);
            h66Var.addView(textView, g2i.d(-1, -1.0f, ws7.D1, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(h66Var);
            view2 = h66Var;
        }
        h66 h66Var2 = (h66) view2;
        float f = this.Q;
        if (f > 0.0f) {
            h66Var2.setLetterTextSize(f);
        }
        h66Var2.setLetterProgress(this.P);
        if (this.J == 2 || this.L || this.M) {
            h66Var2.setLetter("");
            return view2;
        }
        if (i2 != 0 && !this.I) {
            if (i < arrayList.size()) {
                h66Var2.setLetter((String) arrayList.get(i));
                return view2;
            }
            h66Var2.setLetter("");
            return view2;
        }
        if (i == 0) {
            h66Var2.setLetter("");
            return view2;
        }
        int i4 = i - 1;
        if (i4 < arrayList.size()) {
            h66Var2.setLetter((String) arrayList.get(i4));
            return view2;
        }
        h66Var2.setLetter("");
        return view2;
    }

    @Override // mb9
    public final boolean V(int i, int i2, rc9 rc9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (!this.O) {
            int i3 = this.r;
            int i4 = this.w;
            uv2 r = uv2.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = uv2.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = uv2.r(i3).l0;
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

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        int i4 = 7;
        boolean z = this.I;
        int i5 = this.r;
        if (i3 == 0) {
            whf whfVar = (whf) view;
            whfVar.a0.a = false;
            if (this.J != 2 && !this.L) {
                i4 = 58;
            }
            whfVar.b(i4, 1);
            if (this.J == 2) {
                arrayList2 = this.H;
            } else {
                int i6 = this.w;
                uv2 r = uv2.r(i5);
                if (i6 == 2) {
                    hashMap = r.m0;
                    arrayList = uv2.r(i5).n0;
                } else {
                    hashMap = r.k0;
                    arrayList = uv2.r(i5).l0;
                }
                arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - ((i6 == 0 || z) ? 1 : 0)));
            }
            s8d b2 = gg7.w1(i5).b2(Long.valueOf(((jub) arrayList2.get(i2)).user_id));
            whfVar.e(b2, null, null, false);
            whfVar.c(this.y.h(b2.id) >= 0, false);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                qa5 qa5Var = (qa5) view;
                byte b = this.J;
                if (b == 0) {
                    qa5Var.setText(rf6.M0(2131751703, null));
                    return;
                } else if (b == 1) {
                    qa5Var.setText(rf6.M0(2131744776, null));
                    return;
                } else {
                    qa5Var.setText(rf6.M0(2131744777, null));
                    return;
                }
            }
            if (i3 == 4) {
                view.setPadding(0, pm.M(!this.N ? 96.0f : 25.0f), 0, pm.M(18.0f));
                return;
            }
            if (i3 != 7) {
                if (i3 == 8) {
                    ax5 ax5Var = (ax5) view;
                    int i7 = i2 - 2;
                    if (i7 < 0 || i7 >= uv2.r(i5).e0.size()) {
                        return;
                    }
                    ax5Var.a((rv2) uv2.r(i5).e0.get(i7), null);
                    return;
                }
                return;
            }
            xi5 xi5Var = (xi5) view;
            if (this.O && i2 == 1 && i == 1) {
                xi5Var.setText(rf6.M0(2131748793, null));
                return;
            } else if (this.J == 1) {
                xi5Var.setText(rf6.M0(2131744776, null));
                return;
            } else {
                xi5Var.setText(rf6.M0(2131744777, null));
                return;
            }
        }
        rre rreVar = (rre) view;
        boolean z2 = this.x;
        if (z2 || !z) {
            int i8 = ave.A6;
            rreVar.g(i8, i8);
        } else {
            int i9 = ave.Rl;
            rreVar.g(i9, i9);
        }
        if (i != 0) {
            rv2 rv2Var = (rv2) uv2.r(i5).e0.get(i2);
            String str = rv2Var.i;
            if (str != null) {
                String str2 = rv2Var.j;
                if (str2 != null) {
                    rreVar.k(rv2Var.i + " " + rv2Var.j, false);
                    return;
                }
                if (str2 == null) {
                    rreVar.k(str, false);
                    return;
                }
            }
            rreVar.k(rv2Var.j, false);
            return;
        }
        if (z2) {
            if (i2 == 0) {
                rreVar.r(rf6.M0(2131748793, null), "", false, R.drawable.settings_invite, -14899731, -15431455, false);
                return;
            } else {
                if (i2 == 1) {
                    rreVar.r(rf6.M0(2131745900, null), "", false, R.drawable.settings_calls, -11154873, -14175180, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (this.K) {
                rreVar.o(R.drawable.msg_link2, rf6.M0(2131752333, null), false);
                return;
            } else {
                rreVar.o(R.drawable.msg_link2, rf6.M0(2131748752, null), false);
                return;
            }
        }
        if (i2 == 0) {
            rreVar.r(rf6.M0(2131747874, null), "", false, R.drawable.settings_group, -14899731, -15431455, false);
        } else if (i2 == 1) {
            rreVar.r(rf6.M0(2131747887, null), "", false, R.drawable.settings_channel, -11154873, -14175180, false);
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
            this.H = new ArrayList(uv2.r(i2).i0);
            long j = zhf.h(i2).n;
            int size = this.H.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (((jub) this.H.get(i3)).user_id == j) {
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
            Collections.sort(this.H, new wu2(gg7.w1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // mb9, vb9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        rb9 rb9Var = contactsActivity.d;
        if (rb9Var == null || rb9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        rb9 rb9Var2 = contactsActivity.d;
        if (z) {
            rb9Var2.setFastScrollVisible(b != 2);
        } else {
            rb9Var2.setFastScrollVisible(b != 0);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.s;
        if (i == 0) {
            whf whfVar = new whf(context, 58, 1, false);
            whfVar.setCallCellStyle(58);
            view = whfVar;
        } else if (i == 1) {
            view = new rre(context);
        } else if (i == 2) {
            view = new qa5(context, null);
        } else if (i == 3) {
            View hr3Var = new hr3(context, null);
            hr3Var.setPadding(pm.M(rf6.a0 ? 28.0f : 72.0f), pm.M(8.0f), pm.M(rf6.a0 ? 72.0f : 28.0f), pm.M(8.0f));
            view = hr3Var;
        } else if (i == 4) {
            FrameLayout o2aVar = new o2a(this, context, viewGroup, (byte) 10);
            o2aVar.addView(new vv2(context), g2i.e(-1, -2, 17));
            o2aVar.setLayoutParams(new dc9(-1, -2));
            o2aVar.setTag(-33024);
            view = o2aVar;
        } else if (i == 7) {
            view = new xi5(this.s, ave.F6, 21, 14, 5, false, false, null);
        } else if (i == 8) {
            view = new ax5(context, false);
        } else if (i != 9) {
            view = new iga(context, (dd8) null);
        } else {
            View b72Var = new b72(context, (byte) 5);
            b72Var.setId(9);
            b72Var.setTag(-33024);
            view = b72Var;
        }
        return new bb9(view);
    }
}
