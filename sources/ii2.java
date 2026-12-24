// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ii2 extends ai9 {
    public final /* synthetic */ ji2 E;
    public final Context c;
    public final m6a h;
    public hi2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public kp6 e = new kp6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public ii2(ji2 ji2Var, Context context) {
        this.E = ji2Var;
        this.c = context;
        m6a m6aVar = new m6a(true);
        this.h = m6aVar;
        m6aVar.a = new gi2(this);
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f != 1;
    }

    public final TLObject E(int i) {
        m6a m6aVar = this.h;
        ArrayList arrayList = m6aVar.e;
        ArrayList arrayList2 = m6aVar.g;
        int size = arrayList2.size();
        if (size != 0) {
            int i2 = size + 1;
            if (i2 > i) {
                if (i != 0) {
                    return (TLObject) arrayList2.get(i - 1);
                }
                return null;
            }
            i -= i2;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i3 = size2 + 1;
            if (i3 > i) {
                if (i != 0) {
                    return (TLObject) this.d.get(i - 1);
                }
                return null;
            }
            i -= i3;
        }
        int size3 = arrayList.size();
        if (size3 == 0 || size3 + 1 <= i || i == 0) {
            return null;
        }
        return (TLObject) arrayList.get(i - 1);
    }

    public final void F(String str) {
        if (this.n != null) {
            Utilities.g.a(this.n);
            this.n = null;
        }
        this.d.clear();
        this.e.b();
        this.f.clear();
        this.h.f(null, null);
        m6a m6aVar = this.h;
        ji2 ji2Var = this.E;
        byte b = 0;
        m6aVar.g(null, ji2Var.O != 0, false, true, false, bf2.T(ji2Var.n) ? this.E.N : 0L, false, this.E.O, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.E.b.e(true, true);
        wr3 wr3Var = Utilities.g;
        hi2 hi2Var = new hi2(this, str, b);
        this.n = hi2Var;
        wr3Var.c(hi2Var, 300L);
    }

    @Override // gi9
    public final int b() {
        return this.r;
    }

    @Override // gi9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // gi9
    public final void f() {
        cv cvVar;
        this.r = 0;
        m6a m6aVar = this.h;
        int size = m6aVar.g.size();
        if (size != 0) {
            this.w = 0;
            this.r = size + 1 + this.r;
        } else {
            this.w = -1;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i = this.r;
            this.x = i;
            this.r = size2 + 1 + i;
        } else {
            this.x = -1;
        }
        int size3 = m6aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ji2 ji2Var = this.E;
        if (ji2Var.o1 && (cvVar = ji2Var.c) != null) {
            gi9 adapter = cvVar.getAdapter();
            ii2 ii2Var = ji2Var.e;
            if (adapter != ii2Var) {
                cv cvVar2 = ji2Var.c;
                cvVar2.X1 = true;
                cvVar2.Y1 = false;
                cvVar2.setAdapter(ii2Var);
                ji2Var.c.setFastScrollVisible(false);
                ji2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0146 A[Catch: Exception -> 0x015e, TryCatch #0 {Exception -> 0x015e, blocks: (B:69:0x0135, B:71:0x0146, B:73:0x014c, B:74:0x0151, B:76:0x014f), top: B:68:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, xq6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        String str;
        TLObject tLObject;
        int size;
        String str2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        int i2;
        ?? r15;
        int C1;
        int size2;
        String str3;
        int C12;
        int size3;
        int i3;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        ji2 ji2Var = this.E;
        if (i4 != 0) {
            if (i4 == 1) {
                ec5 ec5Var = (ec5) view;
                if (i != this.w) {
                    if (i == this.y) {
                        ec5Var.setText(wi6.M0(2131749224, null));
                        return;
                    } else {
                        if (i == this.x) {
                            ec5Var.setText(wi6.M0(2131751736, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = ji2Var.O;
                if (i5 == 0) {
                    ec5Var.setText(wi6.M0(2131752419, null));
                    return;
                }
                if (i5 == 3) {
                    ec5Var.setText(wi6.M0(2131752265, null));
                    return;
                } else if (ji2Var.s) {
                    ec5Var.setText(wi6.M0(2131752246, null));
                    return;
                } else {
                    ec5Var.setText(wi6.M0(2131752340, null));
                    return;
                }
            }
            return;
        }
        TLObject E = E(i);
        boolean z3 = E instanceof TLRPC.User;
        TLObject tLObject2 = E;
        if (!z3) {
            if (E instanceof TLRPC.ChannelParticipant) {
                long F1 = fc7.F1(((TLRPC.ChannelParticipant) E).peer);
                if (F1 >= 0) {
                    TLRPC.User Z1 = ji2Var.getMessagesController().Z1(Long.valueOf(F1));
                    tLObject2 = Z1;
                    if (Z1 != null) {
                        str = moc.p(Z1);
                        tLObject = Z1;
                    }
                } else {
                    TLRPC.Chat M0 = ji2Var.getMessagesController().M0(Long.valueOf(-F1));
                    tLObject2 = M0;
                    if (M0 != null) {
                        str = bf2.K(M0, false);
                        tLObject = M0;
                    }
                }
                m6a m6aVar = this.h;
                size = m6aVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = m6aVar.n;
                        z = true;
                        if (!z && (size3 = this.d.size()) != 0) {
                            i3 = size3 + 1;
                            if (i3 <= i) {
                                charSequence = (CharSequence) this.f.get(i - 1);
                                if (charSequence != null && !TextUtils.isEmpty(str)) {
                                    if (charSequence.toString().startsWith("@" + str)) {
                                        i2 = i;
                                        z2 = true;
                                        r15 = 0;
                                        if (!z2 && str != null && (size2 = m6aVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = m6aVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                C12 = bm.C1(str, str3);
                                                if (C12 != -1) {
                                                    int length = str3.length();
                                                    if (C12 == 0) {
                                                        length++;
                                                    } else {
                                                        C12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new fs4(p0c.k6, null), C12, length + C12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            C1 = bm.C1(str, str2);
                                            if (C1 != -1) {
                                                r15.setSpan(new fs4(p0c.k6, null), C1, str2.length() + C1, 33);
                                            }
                                        }
                                        ?? r14 = (xq6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = m6aVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    C12 = bm.C1(str, str3);
                                    if (C12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    C1 = bm.C1(str, str2);
                                    if (C1 != -1) {
                                    }
                                }
                                ?? r142 = (xq6) view;
                                r142.setTag(Integer.valueOf(i2));
                                r142.c(tLObject, r15, charSequence, false);
                            }
                            i -= i3;
                        }
                        charSequence = null;
                        z2 = z;
                        i2 = i;
                        r15 = 0;
                        if (!z2) {
                        }
                        if (str2 != null) {
                        }
                        ?? r1422 = (xq6) view;
                        r1422.setTag(Integer.valueOf(i2));
                        r1422.c(tLObject, r15, charSequence, false);
                    }
                    i -= i6;
                }
                str2 = null;
                z = false;
                if (!z) {
                    i3 = size3 + 1;
                    if (i3 <= i) {
                    }
                }
                charSequence = null;
                z2 = z;
                i2 = i;
                r15 = 0;
                if (!z2) {
                }
                if (str2 != null) {
                }
                ?? r14222 = (xq6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = ji2Var.getMessagesController().Z1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        m6a m6aVar2 = this.h;
        size = m6aVar2.g.size();
        if (size != 0) {
        }
        str2 = null;
        z = false;
        if (!z) {
        }
        charSequence = null;
        z2 = z;
        i2 = i;
        r15 = 0;
        if (!z2) {
        }
        if (str2 != null) {
        }
        ?? r142222 = (xq6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        k0c k0cVar;
        ji2 ji2Var = this.E;
        if (i != 0) {
            k0cVar = ((e) ji2Var).resourceProvider;
            view = new ec5(26, k0cVar, this.c);
            view.setBackground(null);
        } else {
            xq6 xq6Var = new xq6(2, 2, null, this.c, ji2Var.e1 == 0);
            xq6Var.H = true;
            xq6Var.setDelegate(new gi2(this));
            view = xq6Var;
        }
        return new lh9(view);
    }
}
