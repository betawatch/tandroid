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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rg5 extends sb9 {
    public final Context c;
    public final l0a d;
    public pg5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ sg5 x;

    public rg5(sg5 sg5Var, Context context) {
        this.x = sg5Var;
        this.c = context;
        l0a l0aVar = new l0a(true);
        this.d = l0aVar;
        l0aVar.a = new qg5(this);
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        View view = yc9Var.a;
        return !((view instanceof sm6) && this.x.V1.contains(Long.valueOf(((sm6) view).getUserId()))) && yc9Var.f == 0;
    }

    @Override // bc9
    public final int b() {
        return this.f;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // bc9
    public final void f() {
        this.f = 1;
        l0a l0aVar = this.d;
        int size = l0aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = l0aVar.e.size();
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        l0a l0aVar = this.d;
        ArrayList arrayList = l0aVar.e;
        ArrayList arrayList2 = l0aVar.g;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                n85 n85Var = (n85) view;
                if (i == this.s) {
                    n85Var.setText(ve6.M0(2131752341, null));
                    return;
                } else {
                    if (i == this.w) {
                        n85Var.setText(ve6.M0(2131749298, null));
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
                sg5 sg5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = fg7.s1(sg5Var.a).X1(Long.valueOf(a87.B1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = fg7.s1(sg5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = ogc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = l0aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = l0aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int z1 = gl.z1(p, str2);
                                if (z1 != -1) {
                                    int length = str2.length();
                                    if (z1 == 0) {
                                        length++;
                                    } else {
                                        z1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(ctb.w0(null, ctb.gh, false)), z1, length + z1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                ae4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = ogc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int z12 = gl.z1(r, str);
                            if (z12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(ctb.w0(null, ctb.gh, false)), z12, str.length() + z12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        sm6 sm6Var = (sm6) view;
                        sm6Var.setTag(Integer.valueOf(i));
                        sm6Var.setCustomImageVisible(sg5Var.V1.contains(Long.valueOf(X1.id)));
                        sm6Var.c(X1, spannableStringBuilder, p, false);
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
                sm6 sm6Var2 = (sm6) view;
                sm6Var2.setTag(Integer.valueOf(i));
                sm6Var2.setCustomImageVisible(sg5Var.V1.contains(Long.valueOf(X1.id)));
                sm6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                sg5 sg5Var2 = this.x;
                if (z) {
                }
                String p2 = ogc.p(X1);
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
                sm6 sm6Var22 = (sm6) view;
                sm6Var22.setTag(Integer.valueOf(i));
                sm6Var22.setCustomImageVisible(sg5Var2.V1.contains(Long.valueOf(X1.id)));
                sm6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        sg5 sg5Var22 = this.x;
        if (z) {
        }
        String p22 = ogc.p(X1);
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
        sm6 sm6Var222 = (sm6) view;
        sm6Var222.setTag(Integer.valueOf(i));
        sm6Var222.setCustomImageVisible(sg5Var22.V1.contains(Long.valueOf(X1.id)));
        sm6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, n85] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm6 sm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? n85Var = new n85(context, null);
                aub.h(ctb.ah, null, n85Var);
                n85Var.setTextColor(ctb.Hh);
                sm6Var = n85Var;
            } else if (i != 2) {
                sm6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                sm6Var = view;
            }
        } else {
            sm6 sm6Var2 = new sm6(this.c, 2, 2, false, null);
            sm6Var2.setCustomRightImage(R.drawable.msg_invited);
            sm6Var2.setNameColor(ctb.w0(null, ctb.eh, false));
            int w0 = ctb.w0(null, ctb.ch, false);
            int w02 = ctb.w0(null, ctb.gh, false);
            sm6Var2.P = true;
            sm6Var2.I = w0;
            sm6Var2.J = w02;
            sm6Var2.setDividerColor(ctb.kh);
            sm6Var = sm6Var2;
        }
        return new db9(sm6Var);
    }
}
