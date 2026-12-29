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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iw2 extends xg9 {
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
    public final sp6 y;
    public final int r = t9f.w0;
    public float P = 1.0f;
    public final ArrayList R = new ArrayList();

    public iw2(ContactsActivity contactsActivity, Context context, int i, boolean z, sp6 sp6Var, int i2) {
        this.S = contactsActivity;
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = sp6Var;
        this.I = i2 != 0;
        this.K = i2 == 2;
    }

    @Override // kg9
    public final String F(int i) {
        if (this.J == 2 || this.M) {
            return null;
        }
        int i2 = this.w;
        int i3 = this.r;
        ArrayList arrayList = i2 == 2 ? jx2.r(i3).n0 : jx2.r(i3).l0;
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

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // xg9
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
                return jx2.r(i2).e0.size() + 2;
            }
            return 0;
        }
        int i3 = this.w;
        jx2 r = jx2.r(i2);
        if (i3 == 2) {
            hashMap = r.m0;
            arrayList = jx2.r(i2).n0;
        } else {
            hashMap = r.k0;
            arrayList = jx2.r(i2).l0;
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
            return jx2.r(i2).e0.size();
        }
        return 1;
    }

    @Override // xg9
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override // xg9
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.O;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < jx2.r(i4).e0.size()) {
            return jx2.r(i4).e0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        jx2 r = jx2.r(i4);
        if (i5 == 2) {
            hashMap = r.m0;
            arrayList = jx2.r(i4).n0;
        } else {
            hashMap = r.k0;
            arrayList = jx2.r(i4).l0;
        }
        if (i5 != 0 && !this.I) {
            if (i >= arrayList.size()) {
                return null;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
            if (i2 < arrayList2.size()) {
                return mk7.w1(i4).b2(Long.valueOf(((zzb) arrayList2.get(i2)).user_id));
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
                    return mk7.w1(i4).b2(Long.valueOf(((zzb) arrayList3.get(i2)).user_id));
                }
                return null;
            }
        } else if (i == 1) {
            if (i2 < this.H.size()) {
                return mk7.w1(i4).b2(Long.valueOf(((zzb) this.H.get(i2)).user_id));
            }
            return null;
        }
        if (!this.x || i2 < 0 || i2 >= jx2.r(i4).e0.size()) {
            return null;
        }
        return jx2.r(i4).e0.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    @Override // xg9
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
        jx2 r = jx2.r(i3);
        if (i4 == 2) {
            hashMap = r.m0;
            arrayList = jx2.r(i3).n0;
        } else {
            hashMap = r.k0;
            arrayList = jx2.r(i3).l0;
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
    @Override // xg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        int size;
        boolean z;
        boolean z2;
        nva nvaVar;
        boolean z3 = false;
        this.M = false;
        byte b = this.J;
        int i = this.r;
        int i2 = this.w;
        int i3 = 2;
        if (b != 2) {
            size = (i2 == 2 ? jx2.r(i).n0 : jx2.r(i).l0).size();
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
            boolean isEmpty = jx2.r(i).e0.isEmpty();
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
            nvaVar = contactsActivity.n;
            if (nvaVar != null) {
                iw2 iw2Var = contactsActivity.b;
                if (iw2Var != null && !iw2Var.M) {
                    z3 = true;
                }
                nvaVar.Z(z3, true);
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
        boolean isEmpty2 = jx2.r(i).e0.isEmpty();
        this.N = !isEmpty2;
        if (this.M) {
        }
        this.O = z2;
        if (z2) {
        }
        ContactsActivity contactsActivity2 = this.S;
        contactsActivity2.m0();
        nvaVar = contactsActivity2.n;
        if (nvaVar != null) {
        }
        contactsActivity2.n0();
        return i3;
    }

    @Override // xg9
    public final View T(int i, View view) {
        int i2 = this.w;
        int i3 = this.r;
        jx2.r(i3);
        jx2 r = jx2.r(i3);
        ArrayList arrayList = i2 == 2 ? r.n0 : r.l0;
        View view2 = view;
        if (view == null) {
            s96 s96Var = new s96(this.s);
            s96Var.setLayoutParams(new ViewGroup.LayoutParams(nm.M(76.0f), nm.M(64.0f)));
            TextView textView = new TextView(s96Var.getContext());
            s96Var.a = textView;
            eu2.t(textView, 1, 22.0f);
            ane.X(textView, yle.v6, null);
            textView.setGravity(17);
            s96Var.addView(textView, euh.d(-1, -1.0f, ex7.D1, 12.0f, 0.0f, 0.0f, 0.0f));
            this.R.add(s96Var);
            view2 = s96Var;
        }
        s96 s96Var2 = (s96) view2;
        float f = this.Q;
        if (f > 0.0f) {
            s96Var2.setLetterTextSize(f);
        }
        s96Var2.setLetterProgress(this.P);
        if (this.J == 2 || this.L || this.M) {
            s96Var2.setLetter("");
            return view2;
        }
        if (i2 != 0 && !this.I) {
            if (i < arrayList.size()) {
                s96Var2.setLetter((String) arrayList.get(i));
                return view2;
            }
            s96Var2.setLetter("");
            return view2;
        }
        if (i == 0) {
            s96Var2.setLetter("");
            return view2;
        }
        int i4 = i - 1;
        if (i4 < arrayList.size()) {
            s96Var2.setLetter((String) arrayList.get(i4));
            return view2;
        }
        s96Var2.setLetter("");
        return view2;
    }

    @Override // xg9
    public final boolean V(int i, int i2, ci9 ci9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (!this.O) {
            int i3 = this.r;
            int i4 = this.w;
            jx2 r = jx2.r(i3);
            if (i4 == 2) {
                hashMap = r.m0;
                arrayList = jx2.r(i3).n0;
            } else {
                hashMap = r.k0;
                arrayList = jx2.r(i3).l0;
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

    @Override // xg9
    public final void W(int i, int i2, ci9 ci9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        int i4 = 7;
        boolean z = this.I;
        int i5 = this.r;
        if (i3 == 0) {
            q9f q9fVar = (q9f) view;
            q9fVar.a0.a = false;
            if (this.J != 2 && !this.L) {
                i4 = 58;
            }
            q9fVar.b(i4, 1);
            if (this.J == 2) {
                arrayList2 = this.H;
            } else {
                int i6 = this.w;
                jx2 r = jx2.r(i5);
                if (i6 == 2) {
                    hashMap = r.m0;
                    arrayList = jx2.r(i5).n0;
                } else {
                    hashMap = r.k0;
                    arrayList = jx2.r(i5).l0;
                }
                arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - ((i6 == 0 || z) ? 1 : 0)));
            }
            k2d b2 = mk7.w1(i5).b2(Long.valueOf(((zzb) arrayList2.get(i2)).user_id));
            q9fVar.e(b2, null, null, false);
            q9fVar.c(this.y.h(b2.id) >= 0, false);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kd5 kd5Var = (kd5) view;
                byte b = this.J;
                if (b == 0) {
                    kd5Var.setText(fj6.M0(2131751703, null));
                    return;
                } else if (b == 1) {
                    kd5Var.setText(fj6.M0(2131744778, null));
                    return;
                } else {
                    kd5Var.setText(fj6.M0(2131744779, null));
                    return;
                }
            }
            if (i3 == 4) {
                view.setPadding(0, nm.M(!this.N ? 96.0f : 25.0f), 0, nm.M(18.0f));
                return;
            }
            if (i3 != 7) {
                if (i3 == 8) {
                    m06 m06Var = (m06) view;
                    int i7 = i2 - 2;
                    if (i7 < 0 || i7 >= jx2.r(i5).e0.size()) {
                        return;
                    }
                    m06Var.a((gx2) jx2.r(i5).e0.get(i7), null);
                    return;
                }
                return;
            }
            bm5 bm5Var = (bm5) view;
            if (this.O && i2 == 1 && i == 1) {
                bm5Var.setText(fj6.M0(2131748793, null));
                return;
            } else if (this.J == 1) {
                bm5Var.setText(fj6.M0(2131744778, null));
                return;
            } else {
                bm5Var.setText(fj6.M0(2131744779, null));
                return;
            }
        }
        pie pieVar = (pie) view;
        boolean z2 = this.x;
        if (z2 || !z) {
            int i8 = yle.A6;
            pieVar.g(i8, i8);
        } else {
            int i9 = yle.Rl;
            pieVar.g(i9, i9);
        }
        if (i != 0) {
            gx2 gx2Var = (gx2) jx2.r(i5).e0.get(i2);
            String str = gx2Var.i;
            if (str != null) {
                String str2 = gx2Var.j;
                if (str2 != null) {
                    pieVar.k(gx2Var.i + " " + gx2Var.j, false);
                    return;
                }
                if (str2 == null) {
                    pieVar.k(str, false);
                    return;
                }
            }
            pieVar.k(gx2Var.j, false);
            return;
        }
        if (z2) {
            if (i2 == 0) {
                pieVar.r(fj6.M0(2131748793, null), "", false, R.drawable.settings_invite, -14899731, -15431455, false);
                return;
            } else {
                if (i2 == 1) {
                    pieVar.r(fj6.M0(2131745900, null), "", false, R.drawable.settings_calls, -11154873, -14175180, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (this.K) {
                pieVar.o(R.drawable.msg_link2, fj6.M0(2131752333, null), false);
                return;
            } else {
                pieVar.o(R.drawable.msg_link2, fj6.M0(2131748752, null), false);
                return;
            }
        }
        if (i2 == 0) {
            pieVar.r(fj6.M0(2131747874, null), "", false, R.drawable.settings_group, -14899731, -15431455, false);
        } else if (i2 == 1) {
            pieVar.r(fj6.M0(2131747887, null), "", false, R.drawable.settings_channel, -11154873, -14175180, false);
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
            this.H = new ArrayList(jx2.r(i2).i0);
            long j = t9f.h(i2).n;
            int size = this.H.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (((zzb) this.H.get(i3)).user_id == j) {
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
            Collections.sort(this.H, new lw2(mk7.w1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // xg9, gh9
    public final void f() {
        X(false);
        ContactsActivity contactsActivity = this.S;
        ch9 ch9Var = contactsActivity.d;
        if (ch9Var == null || ch9Var.getAdapter() != this) {
            return;
        }
        int b = b();
        boolean z = contactsActivity.J;
        ch9 ch9Var2 = contactsActivity.d;
        if (z) {
            ch9Var2.setFastScrollVisible(b != 2);
        } else {
            ch9Var2.setFastScrollVisible(b != 0);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.s;
        if (i == 0) {
            q9f q9fVar = new q9f(context, 58, 1, false);
            q9fVar.setCallCellStyle(58);
            view = q9fVar;
        } else if (i == 1) {
            view = new pie(context);
        } else if (i == 2) {
            view = new kd5(context, null);
        } else if (i == 3) {
            View xs3Var = new xs3(context, null);
            xs3Var.setPadding(nm.M(fj6.a0 ? 28.0f : 72.0f), nm.M(8.0f), nm.M(fj6.a0 ? 72.0f : 28.0f), nm.M(8.0f));
            view = xs3Var;
        } else if (i == 4) {
            FrameLayout p8aVar = new p8a(this, context, viewGroup, (byte) 10);
            p8aVar.addView(new kx2(context), euh.e(-1, -2, 17));
            p8aVar.setLayoutParams(new oh9(-1, -2));
            p8aVar.setTag(-33024);
            view = p8aVar;
        } else if (i == 7) {
            view = new bm5(this.s, yle.F6, 21, 14, 5, false, false, null);
        } else if (i == 8) {
            view = new m06(context, false);
        } else if (i != 9) {
            view = new tma(context, (y69) null);
        } else {
            View h82Var = new h82(context, (byte) 5);
            h82Var.setId(9);
            h82Var.setTag(-33024);
            view = h82Var;
        }
        return new mg9(view);
    }
}
