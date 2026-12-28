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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hw2 extends ff9 {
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
    public final xo6 y;
    public final int r = b6f.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public hw2(ContactsActivity contactsActivity, Context context, int i, boolean z, xo6 xo6Var, int i2) {
        this.S = contactsActivity;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = xo6Var;
        this.I = i2 != 0;
        this.K = i2 == 2;
    }

    @Override // se9
    public final String F(int i) {
        if (this.J == 2 || this.M) {
            return null;
        }
        int i2 = this.w;
        int i3 = this.r;
        ArrayList arrayList = i2 == 2 ? hx2.r(i3).n0 : hx2.r(i3).l0;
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

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // ff9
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
                return hx2.r(i2).e0.size() + 2;
            }
            return 0;
        }
        int i3 = this.w;
        hx2 r = hx2.r(i2);
        if (i3 == 2) {
            hashMap = r.m0;
            arrayList = hx2.r(i2).n0;
        } else {
            hashMap = r.k0;
            arrayList = hx2.r(i2).l0;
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
            return hx2.r(i2).e0.size();
        }
        return 1;
    }

    @Override // ff9
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override // ff9
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.O;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < hx2.r(i4).e0.size()) {
            return hx2.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        hx2 r = hx2.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = hx2.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = hx2.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i >= arrayList.size()) {
                return null;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
            if (i2 < arrayList2.size()) {
                return gj7.w1(i4).b2(Long.valueOf(((rxb) arrayList2.get(i2)).user_id));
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
                    return gj7.w1(i4).b2(Long.valueOf(((rxb) arrayList3.get(i2)).user_id));
                }
                return null;
            }
        } else if (i == 1) {
            if (i2 < this.H.size()) {
                return gj7.w1(i4).b2(Long.valueOf(((rxb) this.H.get(i2)).user_id));
            }
            return null;
        }
        if (!this.x || i2 < 0 || i2 >= hx2.r(i4).e0.size()) {
            return null;
        }
        return hx2.r(i4).e0.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    @Override // ff9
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
        hx2 r = hx2.r(i3);
        if (i4 == 2) {
            hashMap = r.m0;
            arrayList = hx2.r(i3).n0;
        } else {
            hashMap = r.k0;
            arrayList = hx2.r(i3).l0;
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
    @Override // ff9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        tta ttaVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? hx2.r(i).n0 : hx2.r(i).l0).size();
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
            boolean isEmpty = hx2.r(i).e0.isEmpty();
            this.N = !isEmpty;
            z2 = !this.M && this.x && !z && i2 == 0;
            this.O = z2;
            if (z2) {
                i3 = size;
            } else if (isEmpty) {
                i3 = 1;
            }
            ContactsActivity contactsActivity = this.S;
            contactsActivity.m0();
            ttaVar = contactsActivity.n;
            if (ttaVar != null) {
                hw2 hw2Var = contactsActivity.b;
                if (hw2Var != null && !hw2Var.M) {
                    z3 = true;
                }
                ttaVar.Y(z3, true);
            }
            contactsActivity.n0();
            return i3;
        }
        this.M = this.H.isEmpty();
        size = 1;
        if (i2 == 0) {
        }
        z = this.I;
        if (z) {
        }
        boolean isEmpty2 = hx2.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.m0();
        ttaVar = contactsActivity2.n;
        if (ttaVar != null) {
        }
        contactsActivity2.n0();
        return i3;
    }

    @Override // ff9
    public final View T(int i, View view) {
        int i2 = this.w;
        int i3 = this.r;
        hx2.r(i3);
        hx2 r = hx2.r(i3);
        ArrayList arrayList = i2 == 2 ? r.n0 : r.l0;
        View view2 = view;
        if (view == null) {
            o96 o96Var = new o96(this.s);
            o96Var.setLayoutParams(new ViewGroup.LayoutParams(nm.M(76.0f), nm.M(64.0f)));
            TextView textView = new TextView(o96Var.getContext());
            o96Var.a = textView;
            du2.t(textView, 1, 22.0f);
            cke.X(textView, aje.v6, null);
            textView.setGravity(17);
            o96Var.addView(textView, nqh.d(-1, -1.0f, yv7.D1, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(o96Var);
            view2 = o96Var;
        }
        o96 o96Var2 = (o96) view2;
        float f = this.Q;
        if (f > 0.0f) {
            o96Var2.setLetterTextSize(f);
        }
        o96Var2.setLetterProgress(this.P);
        if (this.J == 2 || this.L || this.M) {
            o96Var2.setLetter("");
            return view2;
        }
        if (i2 != 0 && !this.I) {
            if (i < arrayList.size()) {
                o96Var2.setLetter((String) arrayList.get(i));
                return view2;
            }
            o96Var2.setLetter("");
            return view2;
        }
        if (i == 0) {
            o96Var2.setLetter("");
            return view2;
        }
        int i4 = i - 1;
        if (i4 < arrayList.size()) {
            o96Var2.setLetter((String) arrayList.get(i4));
            return view2;
        }
        o96Var2.setLetter("");
        return view2;
    }

    @Override // ff9
    public final boolean V(int i, int i2, kg9 kg9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (!this.O) {
            int i3 = this.r;
            int i4 = this.w;
            hx2 r = hx2.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = hx2.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = hx2.r(i3).l0;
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

    @Override // ff9
    public final void W(int i, int i2, kg9 kg9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        int i4 = 7;
        boolean z = this.I;
        int i5 = this.r;
        if (i3 == 0) {
            y5f y5fVar = (y5f) view;
            y5fVar.a0.a = false;
            if (this.J != 2 && !this.L) {
                i4 = 58;
            }
            y5fVar.b(i4, 1);
            if (this.J == 2) {
                arrayList2 = this.H;
            } else {
                int i6 = this.w;
                hx2 r = hx2.r(i5);
                if (i6 == 2) {
                    hashMap = r.m0;
                    arrayList = hx2.r(i5).n0;
                } else {
                    hashMap = r.k0;
                    arrayList = hx2.r(i5).l0;
                }
                arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - ((i6 == 0 || z) ? 1 : 0)));
            }
            qzc b2 = gj7.w1(i5).b2(Long.valueOf(((rxb) arrayList2.get(i2)).user_id));
            y5fVar.e(b2, null, null, false);
            y5fVar.c(this.y.h(b2.id) >= 0, false);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                id5 id5Var = (id5) view;
                byte b = this.J;
                if (b == 0) {
                    id5Var.setText(ki6.M0(2131751703, null));
                    return;
                } else if (b == 1) {
                    id5Var.setText(ki6.M0(2131744811, null));
                    return;
                } else {
                    id5Var.setText(ki6.M0(2131744812, null));
                    return;
                }
            }
            if (i3 == 4) {
                view.setPadding(0, nm.M(!this.N ? 96.0f : 25.0f), 0, nm.M(18.0f));
                return;
            }
            if (i3 != 7) {
                if (i3 == 8) {
                    l06 l06Var = (l06) view;
                    int i7 = i2 - 2;
                    if (i7 < 0 || i7 >= hx2.r(i5).e0.size()) {
                        return;
                    }
                    l06Var.a((ex2) hx2.r(i5).e0.get(i7), null);
                    return;
                }
                return;
            }
            zl5 zl5Var = (zl5) view;
            if (this.O && i2 == 1 && i == 1) {
                zl5Var.setText(ki6.M0(2131748793, null));
                return;
            } else if (this.J == 1) {
                zl5Var.setText(ki6.M0(2131744811, null));
                return;
            } else {
                zl5Var.setText(ki6.M0(2131744812, null));
                return;
            }
        }
        tfe tfeVar = (tfe) view;
        boolean z2 = this.x;
        if (z2 || !z) {
            int i8 = aje.A6;
            tfeVar.g(i8, i8);
        } else {
            int i9 = aje.Rl;
            tfeVar.g(i9, i9);
        }
        if (i != 0) {
            ex2 ex2Var = (ex2) hx2.r(i5).e0.get(i2);
            String str = ex2Var.i;
            if (str != null) {
                String str2 = ex2Var.j;
                if (str2 != null) {
                    tfeVar.k(ex2Var.i + " " + ex2Var.j, false);
                    return;
                }
                if (str2 == null) {
                    tfeVar.k(str, false);
                    return;
                }
            }
            tfeVar.k(ex2Var.j, false);
            return;
        }
        if (z2) {
            if (i2 == 0) {
                tfeVar.r(ki6.M0(2131748793, null), "", false, R.drawable.settings_invite, -14899731, -15431455, false);
                return;
            } else {
                if (i2 == 1) {
                    tfeVar.r(ki6.M0(2131745933, null), "", false, R.drawable.settings_calls, -11154873, -14175180, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (this.K) {
                tfeVar.o(R.drawable.msg_link2, ki6.M0(2131752333, null), false);
                return;
            } else {
                tfeVar.o(R.drawable.msg_link2, ki6.M0(2131748752, null), false);
                return;
            }
        }
        if (i2 == 0) {
            tfeVar.r(ki6.M0(2131747907, null), "", false, R.drawable.settings_group, -14899731, -15431455, false);
        } else if (i2 == 1) {
            tfeVar.r(ki6.M0(2131747920, null), "", false, R.drawable.settings_channel, -11154873, -14175180, false);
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
            this.H = new ArrayList(hx2.r(i2).i0);
            long j = b6f.h(i2).n;
            int size = this.H.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (((rxb) this.H.get(i3)).user_id == j) {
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
            Collections.sort(this.H, new kw2(gj7.w1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // ff9, of9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        kf9 kf9Var = contactsActivity.d;
        if (kf9Var == null || kf9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        kf9 kf9Var2 = contactsActivity.d;
        if (z) {
            kf9Var2.setFastScrollVisible(b != 2);
        } else {
            kf9Var2.setFastScrollVisible(b != 0);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.s;
        if (i == 0) {
            y5f y5fVar = new y5f(context, 58, 1, false);
            y5fVar.setCallCellStyle(58);
            view = y5fVar;
        } else if (i == 1) {
            view = new tfe(context);
        } else if (i == 2) {
            view = new id5(context, null);
        } else if (i == 3) {
            View ws3Var = new ws3(context, null);
            ws3Var.setPadding(nm.M(ki6.a0 ? 28.0f : 72.0f), nm.M(8.0f), nm.M(ki6.a0 ? 72.0f : 28.0f), nm.M(8.0f));
            view = ws3Var;
        } else if (i == 4) {
            FrameLayout u6aVar = new u6a(this, context, viewGroup, (byte) 10);
            u6aVar.addView(new ix2(context), nqh.e(-1, -2, 17));
            u6aVar.setLayoutParams(new wf9(-1, -2));
            u6aVar.setTag(-33024);
            view = u6aVar;
        } else if (i == 7) {
            view = new zl5(this.s, aje.F6, 21, 14, 5, false, false, null);
        } else if (i == 8) {
            view = new l06(context, false);
        } else if (i != 9) {
            view = new yka(context, (g59) null);
        } else {
            View g82Var = new g82(context, (byte) 5);
            g82Var.setId(9);
            g82Var.setTag(-33024);
            view = g82Var;
        }
        return new ue9(view);
    }
}
