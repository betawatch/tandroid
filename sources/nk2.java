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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nk2 extends tn9 {
    public final /* synthetic */ ok2 H;
    public final Context c;
    public final wca h;
    public mk2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public jv6 e = new jv6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public nk2(ok2 ok2Var, Context context) {
        this.H = ok2Var;
        this.c = context;
        wca wcaVar = new wca(true);
        this.h = wcaVar;
        wcaVar.a = new lk2(this);
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f != 1;
    }

    public final TLObject E(int i) {
        wca wcaVar = this.h;
        ArrayList arrayList = wcaVar.e;
        ArrayList arrayList2 = wcaVar.g;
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
        wca wcaVar = this.h;
        ok2 ok2Var = this.H;
        byte b = 0;
        wcaVar.g(null, ok2Var.R != 0, false, true, false, fh2.T(ok2Var.n) ? this.H.Q : 0L, false, this.H.R, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.H.b.e(true, true);
        nv3 nv3Var = Utilities.g;
        mk2 mk2Var = new mk2(this, str, b);
        this.n = mk2Var;
        nv3Var.c(mk2Var, 300L);
    }

    @Override // zn9
    public final int b() {
        return this.r;
    }

    @Override // zn9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // zn9
    public final void f() {
        ew ewVar;
        this.r = 0;
        wca wcaVar = this.h;
        int size = wcaVar.g.size();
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
        int size3 = wcaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ok2 ok2Var = this.H;
        if (ok2Var.r1 && (ewVar = ok2Var.c) != null) {
            zn9 adapter = ewVar.getAdapter();
            nk2 nk2Var = ok2Var.e;
            if (adapter != nk2Var) {
                ew ewVar2 = ok2Var.c;
                ewVar2.a2 = true;
                ewVar2.b2 = false;
                ewVar2.setAdapter(nk2Var);
                ok2Var.c.setFastScrollVisible(false);
                ok2Var.c.setVerticalScrollBarEnabled(true);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, ww6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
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
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        ok2 ok2Var = this.H;
        if (i4 != 0) {
            if (i4 == 1) {
                rh5 rh5Var = (rh5) view;
                if (i != this.w) {
                    if (i == this.y) {
                        rh5Var.setText(uo6.M0(2131749194, null));
                        return;
                    } else {
                        if (i == this.x) {
                            rh5Var.setText(uo6.M0(2131751703, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = ok2Var.R;
                if (i5 == 0) {
                    rh5Var.setText(uo6.M0(2131752387, null));
                    return;
                }
                if (i5 == 3) {
                    rh5Var.setText(uo6.M0(2131752233, null));
                    return;
                } else if (ok2Var.s) {
                    rh5Var.setText(uo6.M0(2131752214, null));
                    return;
                } else {
                    rh5Var.setText(uo6.M0(2131752308, null));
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
                long F1 = qh7.F1(((TLRPC.ChannelParticipant) E).peer);
                if (F1 >= 0) {
                    TLRPC.User b2 = ok2Var.getMessagesController().b2(Long.valueOf(F1));
                    tLObject2 = b2;
                    if (b2 != null) {
                        str = lvc.p(b2);
                        tLObject = b2;
                    }
                } else {
                    TLRPC.Chat O0 = ok2Var.getMessagesController().O0(Long.valueOf(-F1));
                    tLObject2 = O0;
                    if (O0 != null) {
                        str = fh2.K(O0, false);
                        tLObject = O0;
                    }
                }
                wca wcaVar = this.h;
                size = wcaVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = wcaVar.n;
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
                                        if (!z2 && str != null && (size2 = wcaVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = wcaVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                C12 = cn.C1(str, str3);
                                                if (C12 != -1) {
                                                    int length = str3.length();
                                                    if (C12 == 0) {
                                                        length++;
                                                    } else {
                                                        C12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new dx4(d7c.k6, null), C12, length + C12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            C1 = cn.C1(str, str2);
                                            if (C1 != -1) {
                                                r15.setSpan(new dx4(d7c.k6, null), C1, str2.length() + C1, 33);
                                            }
                                        }
                                        ?? r14 = (ww6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = wcaVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    C12 = cn.C1(str, str3);
                                    if (C12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    C1 = cn.C1(str, str2);
                                    if (C1 != -1) {
                                    }
                                }
                                ?? r142 = (ww6) view;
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
                        ?? r1422 = (ww6) view;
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
                ?? r14222 = (ww6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = ok2Var.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        wca wcaVar2 = this.h;
        size = wcaVar2.g.size();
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
        ?? r142222 = (ww6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        z6c z6cVar;
        ok2 ok2Var = this.H;
        if (i != 0) {
            z6cVar = ((e) ok2Var).resourceProvider;
            view = new rh5(26, z6cVar, this.c);
            view.setBackground(null);
        } else {
            ww6 ww6Var = new ww6(2, 2, null, this.c, ok2Var.h1 == 0);
            ww6Var.K = true;
            ww6Var.setDelegate(new lk2(this));
            view = ww6Var;
        }
        return new en9(view);
    }
}
