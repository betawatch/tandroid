// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tp5 extends no9 {
    public final Context c;
    public final oda d;
    public rp5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ up5 x;

    public tp5(up5 up5Var, Context context) {
        this.x = up5Var;
        this.c = context;
        oda odaVar = new oda(true);
        this.d = odaVar;
        odaVar.a = new sp5(this);
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        View view = pp9Var.a;
        return !((view instanceof sw6) && this.x.Y1.contains(Long.valueOf(((sw6) view).getUserId()))) && pp9Var.f == 0;
    }

    @Override // to9
    public final int b() {
        return this.f;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // to9
    public final void f() {
        this.f = 1;
        oda odaVar = this.d;
        int size = odaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = odaVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User b2;
        int size;
        String str;
        boolean z2;
        int size2;
        oda odaVar = this.d;
        ArrayList arrayList = odaVar.e;
        ArrayList arrayList2 = odaVar.g;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                mh5 mh5Var = (mh5) view;
                if (i == this.s) {
                    mh5Var.setText(qo6.M0(2131752308, null));
                    return;
                } else {
                    if (i == this.w) {
                        mh5Var.setText(qo6.M0(2131749194, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i3 = this.s;
        if (i3 >= 0 && i > i3) {
            if (i < arrayList2.size() + i3 + 1) {
                tLObject = (TLObject) arrayList2.get((i - this.s) - 1);
                z = tLObject instanceof TLRPC.User;
                up5 up5Var = this.x;
                if (z) {
                    b2 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    b2 = kq7.w1(up5Var.a).b2(Long.valueOf(vh7.F1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    b2 = kq7.w1(up5Var.a).b2(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = zfe.p(b2);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = odaVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = odaVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = an.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(ord.v0(null, ord.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = zfe.r(b2);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = an.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(ord.v0(null, ord.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        sw6 sw6Var = (sw6) view;
                        sw6Var.setTag(Integer.valueOf(i));
                        sw6Var.setCustomImageVisible(up5Var.Y1.contains(Long.valueOf(b2.id)));
                        sw6Var.c(b2, spannableStringBuilder, p, false);
                    }
                    i -= i4;
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p = null;
                if (str != null) {
                }
                sw6 sw6Var2 = (sw6) view;
                sw6Var2.setTag(Integer.valueOf(i));
                sw6Var2.setCustomImageVisible(up5Var.Y1.contains(Long.valueOf(b2.id)));
                sw6Var2.c(b2, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                up5 up5Var2 = this.x;
                if (z) {
                }
                String p2 = zfe.p(b2);
                size = arrayList2.size();
                if (size != 0) {
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p2 = null;
                if (str != null) {
                }
                sw6 sw6Var22 = (sw6) view;
                sw6Var22.setTag(Integer.valueOf(i));
                sw6Var22.setCustomImageVisible(up5Var2.Y1.contains(Long.valueOf(b2.id)));
                sw6Var22.c(b2, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        up5 up5Var22 = this.x;
        if (z) {
        }
        String p22 = zfe.p(b2);
        size = arrayList2.size();
        if (size != 0) {
        }
        str = null;
        z2 = false;
        if (z2) {
        }
        p22 = null;
        if (str != null) {
        }
        sw6 sw6Var222 = (sw6) view;
        sw6Var222.setTag(Integer.valueOf(i));
        sw6Var222.setCustomImageVisible(up5Var22.Y1.contains(Long.valueOf(b2.id)));
        sw6Var222.c(b2, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, mh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        sw6 sw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? mh5Var = new mh5(context, null);
                qsd.h(ord.Sg, null, mh5Var);
                mh5Var.setTextColor(ord.zh);
                sw6Var = mh5Var;
            } else if (i != 2) {
                sw6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new bp9(-1, an.M(56.0f)));
                sw6Var = view;
            }
        } else {
            sw6 sw6Var2 = new sw6(2, 2, null, this.c, false);
            sw6Var2.setCustomRightImage(R.drawable.msg_invited);
            sw6Var2.setNameColor(ord.v0(null, ord.Wg, false));
            int v0 = ord.v0(null, ord.Ug, false);
            int v02 = ord.v0(null, ord.Yg, false);
            sw6Var2.S = true;
            sw6Var2.L = v0;
            sw6Var2.M = v02;
            sw6Var2.setDividerColor(ord.ch);
            sw6Var = sw6Var2;
        }
        return new yn9(sw6Var);
    }
}
