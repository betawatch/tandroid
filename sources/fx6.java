// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.Rating;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fx6 implements uhb, li4, i38, m12, q88, vy1, ne8, hd8, x4g, znf, rpf, q2a, qk, jj2, fk9, kv9, to4, vnf, cz9 {
    public final /* synthetic */ byte a;
    public Object b;

    public fx6(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new h48();
                break;
            case 12:
                this.b = new Paint();
                break;
            case 15:
                this.b = new tm6((byte) 25);
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    @Override // m12
    public final void A0() {
        pm.x1(((x68) this.b).fragmentView.findFocus());
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        ((zk9) this.b).D0(i, i2, z);
    }

    @Override // vy1
    public final void B0() {
        byte b = this.a;
    }

    @Override // hd8
    public final void C(id8 id8Var) {
        boolean z;
        int intValue = ((Integer) id8Var.getTag()).intValue();
        pe8 pe8Var = (pe8) ((st) this.b).e;
        ur6 ur6Var = pe8Var.N;
        int i = -1;
        if (ur6Var != null) {
            ds6 ds6Var = (ds6) ur6Var.e.get(intValue);
            boolean containsKey = pe8Var.b.containsKey(Integer.valueOf(ds6Var.C));
            z = !containsKey;
            if (!containsKey && pe8Var.L > 0 && pe8Var.b.size() >= pe8Var.L) {
                j1();
                return;
            }
            if (pe8Var.e && !containsKey) {
                i = pe8Var.c.size();
            }
            id8Var.e(i, z, true);
            pe8Var.i0(intValue, ds6Var);
        } else {
            pm.x1(pe8Var.getParentActivity().getCurrentFocus());
            hs6 hs6Var = (hs6) pe8Var.f.get(intValue);
            boolean containsKey2 = pe8Var.b.containsKey(hs6Var.B);
            z = !containsKey2;
            if (!containsKey2 && pe8Var.L > 0 && pe8Var.b.size() >= pe8Var.L) {
                j1();
                return;
            }
            if (pe8Var.e && !containsKey2) {
                i = pe8Var.c.size();
            }
            id8Var.e(i, z, true);
            pe8Var.i0(intValue, hs6Var);
        }
        pe8Var.u0(z ? 1 : 2);
        pe8Var.w0.w();
    }

    @Override // li4
    public final void C0(mi4 mi4Var, boolean z) {
        tr1 tr1Var = ((rq7) this.b).x;
        if (tr1Var != null) {
            tr1Var.C(mi4Var.a);
        }
    }

    @Override // vy1
    public final void D() {
        byte b = this.a;
    }

    @Override // rpf
    public final int D0() {
        cc9 cc9Var = (cc9) this.b;
        return cc9Var.n - cc9Var.B();
    }

    @Override // fk9
    public final void E(gk9 gk9Var, int i, int i2) {
        yl9 yl9Var;
        ate textSelectionHelper;
        cq9 cq9Var = (cq9) this.b;
        if (cq9Var.J || i == i2 || (yl9Var = cq9Var.H) == null || (textSelectionHelper = yl9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        cq9Var.post(new o01((Object) this, (Object) gk9Var, i2, (Object) textSelectionHelper, i, (byte) 6));
    }

    @Override // vy1
    public final void E0() {
        switch (this.a) {
            case 9:
                ((xb8) this.b).requestLayout();
                break;
        }
    }

    @Override // li4
    public final boolean F() {
        return false;
    }

    @Override // jj2
    public final boolean F0(float f, float f2) {
        do9 do9Var = (do9) this.b;
        co9 j0 = do9Var.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        do9Var.g0 = j0;
        return j0 != null;
    }

    @Override // q88
    public final void G0(fje fjeVar) {
        m mVar = (m) this.b;
        mVar.M0 = fjeVar;
        mVar.P0(fjeVar.info);
    }

    @Override // m12
    public final boolean G1() {
        return false;
    }

    @Override // rpf
    public final int H(View view) {
        return cc9.y(view) - ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).topMargin;
    }

    @Override // vy1
    public final void H0(View view, CharSequence charSequence, boolean z) {
        byte b = this.a;
    }

    @Override // vy1
    public final void I() {
        byte b = this.a;
    }

    @Override // jj2
    public final void J(float f, float f2) {
        fp9 fp9Var;
        ac2 ac2Var;
        do9 do9Var = (do9) this.b;
        co9 co9Var = do9Var.g0;
        if (co9Var == null || (ac2Var = (fp9Var = do9Var.a).F) == null) {
            return;
        }
        ac2Var.L0(fp9Var.E, co9Var.c);
    }

    @Override // fk9
    public final void J0(CharSequence charSequence) {
        yl9 yl9Var = ((cq9) this.b).H;
        if (yl9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        yl9Var.a.D4(charSequence.toString());
    }

    @Override // vy1
    public final void K(CharSequence charSequence, boolean z, int i, int i2, long j) {
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (!xb8Var.k2) {
                    xb8Var.U(j <= 0);
                    break;
                } else {
                    pm.i3(new uu((Object) this, j, (byte) 24), 200L);
                    break;
                }
            default:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                ArrayList arrayList = popupNotificationActivity.e0;
                if (popupNotificationActivity.U != null) {
                    int i3 = popupNotificationActivity.W;
                    if (i3 >= 0 && i3 < arrayList.size()) {
                        arrayList.remove(popupNotificationActivity.W);
                    }
                    gg7.w1(popupNotificationActivity.U.K1).u3(z77.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.j1(), Math.max(0, popupNotificationActivity.U.j1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
                    popupNotificationActivity.U = null;
                    popupNotificationActivity.f();
                    break;
                }
                break;
        }
    }

    @Override // vy1
    public final khd L() {
        id6 id6Var;
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (!xb8Var.s1.f) {
                    return null;
                }
                efb efbVar = xb8Var.n0;
                if (efbVar != null && (id6Var = efbVar.E0) != null) {
                    if (id6Var.s == null ? false : !r0.messages_enabled) {
                        return null;
                    }
                }
                return xb8Var.r3;
            default:
                return null;
        }
    }

    @Override // vy1
    public final void L0(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // fk9
    public final boolean M(gk9 gk9Var) {
        hm0 hm0Var;
        ClipData primaryClip;
        int indexOf;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var != null && (hm0Var = cq9Var.y) != null) {
            om9 om9Var = yl9Var.a;
            ClipboardManager clipboardManager = (ClipboardManager) om9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = om9Var.G4(vm9.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !om9.K3((hm0) G4.get(0))) && (indexOf = om9Var.w3.indexOf(hm0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(gk9Var.getSelectionStart(), gk9Var.getSelectionEnd()));
                                boolean U4 = om9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(gk9Var.getSelectionStart(), gk9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    om9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // vy1
    public final boolean M0() {
        byte b = this.a;
        return false;
    }

    @Override // vy1
    public final void N(float f, int i) {
        switch (this.a) {
            case 9:
                s sVar = ((xb8) this.b).n2;
                if (sVar != null) {
                    sVar.n(f, i);
                    break;
                }
                break;
        }
    }

    @Override // jj2
    public final boolean N0(View view, float f, float f2) {
        do9 do9Var = (do9) this.b;
        if (do9Var.g0 == null) {
            return false;
        }
        co9 j0 = do9Var.j0(f, f2);
        co9 co9Var = do9Var.g0;
        if (j0 != co9Var) {
            return false;
        }
        fp9 fp9Var = do9Var.a;
        ac2 ac2Var = fp9Var.F;
        if (ac2Var == null) {
            return true;
        }
        ac2Var.k0(fp9Var.E, co9Var.c);
        return true;
    }

    @Override // vy1
    public final void O() {
        byte b = this.a;
    }

    @Override // uhb
    public final void O0(byte[] bArr, int i, int i2, thb thbVar, zt2 zt2Var) {
        v43 a;
        h48 h48Var = (h48) this.b;
        h48Var.L(i2 + i, bArr);
        h48Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (h48Var.a() > 0) {
            a7i.e("Incomplete Mp4Webvtt Top Level box header found.", h48Var.a() >= 8);
            int m = h48Var.m() - 8;
            if (h48Var.m() == 1987343459) {
                CharSequence charSequence = null;
                u43 u43Var = null;
                while (m > 0) {
                    a7i.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = h48Var.m();
                    int m3 = h48Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = h48Var.a;
                    int i4 = h48Var.b;
                    String str = pjf.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    h48Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        v8g v8gVar = new v8g();
                        w8g.e(str2, v8gVar);
                        u43Var = v8gVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = w8g.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (u43Var != null) {
                    u43Var.a = charSequence;
                    u43Var.b = null;
                    a = u43Var.a();
                } else {
                    Pattern pattern = w8g.a;
                    v8g v8gVar2 = new v8g();
                    v8gVar2.c = charSequence;
                    a = v8gVar2.a().a();
                }
                arrayList.add(a);
            } else {
                h48Var.O(m);
            }
        }
        zt2Var.accept(new y43(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // cz9
    public final boolean O1(int i, View view) {
        t8d t8dVar;
        lqc lqcVar;
        tla tlaVar = (tla) this.b;
        e eVar = tlaVar.k1;
        if (eVar != null) {
            boolean q0 = tlaVar.q0();
            if (tla.a0(i, q0) != null) {
                byte b = 5;
                if (q0) {
                    if (gd2.w(5, eVar.getMessagesController().O0(Long.valueOf(tlaVar.W0.id)))) {
                        lqcVar = tlaVar.W0.main_tab;
                        if (lqcVar != null || (i != tla.b0(lqcVar) && tlaVar.I1 != i)) {
                            wx5 K = wx5.K(eVar, view);
                            K.Z(ave.Z(pm.M(24.0f), ave.u0(ave.X5, tlaVar.u1)));
                            K.b(R.drawable.tabs_reorder, rf6.M0(2131746153, null), new f84(this, q0, i, b), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (tlaVar.c1 == eVar.getUserConfig().e() && (t8dVar = tlaVar.X0) != null) {
                    lqcVar = t8dVar.main_tab;
                    if (lqcVar != null) {
                    }
                    wx5 K2 = wx5.K(eVar, view);
                    K2.Z(ave.Z(pm.M(24.0f), ave.u0(ave.X5, tlaVar.u1)));
                    K2.b(R.drawable.tabs_reorder, rf6.M0(2131746153, null), new f84(this, q0, i, b), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vy1
    public final void P(boolean z) {
        byte b = this.a;
    }

    @Override // vy1
    public final void P0() {
        byte b = this.a;
    }

    @Override // vy1
    public final void Q0() {
        switch (this.a) {
            case 9:
                break;
            default:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                z77 z77Var = popupNotificationActivity.U;
                if (z77Var != null) {
                    gg7.w1(z77Var.K1).U4(0, popupNotificationActivity.O, z77.E0(popupNotificationActivity.U.k), 0L, null);
                    break;
                }
                break;
        }
    }

    @Override // q88
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        return false;
    }

    @Override // fk9
    public final void R0(Editable editable) {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        if (cq9Var.y != null) {
            cq9Var.D(editable);
            cq9Var.K();
            cq9.b(cq9Var.y.b, editable);
            cq9Var.B();
            cq9Var.G();
            int i = 0;
            if (cq9Var.m() && !cq9Var.j()) {
                ((dkc) cq9Var.y.b).collapsed = false;
            }
            cq9Var.H();
            yl9 yl9Var = cq9Var.H;
            if (yl9Var != null) {
                om9 om9Var = yl9Var.a;
                dl9 dl9Var = om9Var.U3;
                if (dl9Var != null) {
                    dl9Var.g();
                }
                om9Var.s3.onContentChanged();
            }
            yl9 yl9Var2 = cq9Var.H;
            if (yl9Var2 != null) {
                yl9Var2.a.s3.o(cq9Var, cq9.E(editable.toString()));
            }
            String obj = editable.toString();
            hm0 hm0Var2 = cq9Var.y;
            if (hm0Var2 != null && obj != null && hm0Var2.c == 0 && (hm0Var2.b instanceof ilc) && obj.equals("> ")) {
                i = 6;
            }
            if (i == 0 || cq9Var.H == null) {
                h86 r = cq9.r(cq9Var.y, editable.toString());
                if (r != null && cq9Var.H != null) {
                    cq9Var.post(new yy8(this, cq9Var.y, r, (byte) 12));
                }
            } else {
                cq9Var.post(new he4((Object) this, (Object) cq9Var.y, i, (byte) 14));
            }
            if (cq9Var.c0 || ((hm0Var = cq9Var.y) != null && (hm0Var.b instanceof mlc))) {
                cq9Var.invalidate();
            }
        }
    }

    @Override // vnf
    public final boolean T() {
        return ((i2a) this.b).a0.i != null;
    }

    @Override // fk9
    public final void T0(gk9 gk9Var) {
        int length;
        Spanned spanned;
        boolean z;
        boolean z2;
        byte b;
        int i;
        gk9 editText;
        Editable text;
        cq9 cq9Var = (cq9) this.b;
        if (cq9Var.H == null || cq9Var.y == null) {
            return;
        }
        String obj = gk9Var.getText().toString();
        cq9Var.H.a.s3.o(cq9Var, null);
        String E = cq9.E(obj);
        byte b2 = 0;
        if (E != null) {
            ArrayList a = rj9.a(E);
            if (!a.isEmpty()) {
                cq9Var.C((rj9) a.get(0));
                return;
            }
        }
        int p = cq9.p(gk9Var.getText().toString());
        if (p != 0) {
            cq9Var.H.c(cq9Var.y, p);
            return;
        }
        h86 q = cq9.q(cq9Var.y, gk9Var.getText().toString());
        if (q != null) {
            cq9Var.H.d(cq9Var.y, (wjc) q.f, q.b, q.c, q.d, q.e);
            return;
        }
        if ((cq9Var.y.b instanceof mlc) && cq9Var.f.length() > 0) {
            cq9Var.g();
            return;
        }
        yl9 yl9Var = cq9Var.H;
        hm0 hm0Var = cq9Var.y;
        om9 om9Var = yl9Var.a;
        ArrayList arrayList = om9Var.A4;
        kgf kgfVar = om9Var.j3;
        ArrayList arrayList2 = om9Var.w3;
        int indexOf = arrayList2.indexOf(hm0Var);
        if (indexOf >= 0) {
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            View L1 = om9Var.L1(hm0Var);
            boolean z3 = L1 instanceof cq9;
            if (z3) {
                gk9 editText2 = ((cq9) L1).getEditText();
                Spanned text2 = editText2.getText();
                length = editText2.getSelectionEnd();
                spanned = text2;
            } else {
                SpannableStringBuilder z4 = cq9.z(hm0Var.b);
                length = z4.length();
                spanned = z4;
            }
            if (length < 0 || length > spanned.length()) {
                length = spanned.length();
            }
            if (spanned.length() == 0) {
                if (!hm0Var.k.isEmpty()) {
                    ArrayList arrayList3 = hm0Var.k;
                    arrayList3.remove(arrayList3.size() - 1);
                    om9Var.C4();
                    kgfVar.O(false);
                    dl9 dl9Var2 = om9Var.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                    om9Var.post(new kl9(om9Var, hm0Var, (byte) 27));
                    return;
                }
                if (hm0Var.c > 0) {
                    om9Var.y2(indexOf);
                    om9Var.C4();
                    kgfVar.O(false);
                    dl9 dl9Var3 = om9Var.U3;
                    if (dl9Var3 != null) {
                        dl9Var3.h();
                    }
                    om9Var.post(new kl9(om9Var, hm0Var, (byte) 28));
                    return;
                }
            }
            CharSequence subSequence = spanned.subSequence(0, length);
            CharSequence subSequence2 = spanned.subSequence(length, spanned.length());
            wjc wjcVar = hm0Var.b;
            ArrayList arrayList4 = hm0Var.k;
            if (wjcVar instanceof dkc) {
                long a2 = tj9.a();
                urc urcVar = ((dkc) hm0Var.b).caption_text;
                if (urcVar == null || (urcVar instanceof isc)) {
                    z = true;
                } else {
                    z = true;
                    om9Var.x3.put(Long.valueOf(a2), urcVar);
                }
                arrayList4.add(Long.valueOf(a2));
                wjcVar = new ilc();
                hm0Var.b = wjcVar;
                z2 = z;
            } else {
                z = true;
                z2 = false;
            }
            cq9.b(wjcVar, subSequence);
            ilc ilcVar = new ilc();
            cq9.b(ilcVar, subSequence2);
            int i2 = hm0Var.d;
            if (i2 > 0) {
                i2++;
            }
            hm0 hm0Var2 = new hm0(ilcVar, hm0Var.c, i2);
            hm0Var2.e = hm0Var.e;
            hm0Var2.k.addAll(arrayList4);
            int i3 = indexOf + 1;
            arrayList2.add(i3, hm0Var2);
            om9Var.C4();
            if (z2) {
                kgfVar.O(false);
                dl9 dl9Var4 = om9Var.U3;
                if (dl9Var4 != null) {
                    dl9Var4.h();
                }
                om9Var.post(new kl9(om9Var, hm0Var2, (byte) 29));
                return;
            }
            if (z3 && (text = (editText = ((cq9) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                editText.m2 = z;
                text.delete(length, text.length());
                editText.m2 = false;
            }
            kgfVar.T();
            om9Var.z4(i3);
            int indexOf2 = arrayList.indexOf(hm0Var2);
            if (indexOf2 < 0) {
                kgfVar.f();
            } else {
                ac9 itemAnimator = om9Var.getItemAnimator();
                om9Var.setItemAnimator(null);
                kgfVar.i(indexOf2);
                if (hm0Var.d <= 0 || (i = indexOf2 + 1) >= arrayList.size()) {
                    b = 1;
                } else {
                    b = 1;
                    kgfVar.m(i, (arrayList.size() - indexOf2) - 1);
                }
                om9Var.post(new ll9(om9Var, itemAnimator, b));
            }
            dl9 dl9Var5 = om9Var.U3;
            if (dl9Var5 != null) {
                dl9Var5.h();
            }
            om9Var.post(new tl9(om9Var, hm0Var2, b2));
        }
    }

    @Override // jj2
    public final boolean U() {
        return true;
    }

    @Override // rpf
    public final View U0(int i) {
        return ((cc9) this.b).q(i);
    }

    @Override // vy1
    public final void V0() {
        byte b = this.a;
    }

    @Override // vy1
    public final void W() {
        byte b = this.a;
    }

    @Override // fk9
    public final boolean W0(boolean z) {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var == null || (hm0Var = cq9Var.y) == null) {
            return false;
        }
        return yl9Var.a.e4(hm0Var, z);
    }

    @Override // vy1
    public final nu1 X() {
        byte b = this.a;
        return null;
    }

    @Override // vy1
    public final void X0(int i) {
        byte b = this.a;
    }

    @Override // vy1
    public final void Y0() {
        String str;
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (!xb8Var.i1) {
                    if (xb8Var.A2 == null) {
                        xj5 xj5Var = new xj5(9, xb8Var.f0, xb8Var.getContext(), false);
                        xb8Var.A2 = xj5Var;
                        xj5Var.setVisibility(8);
                        xb8Var.addView(xb8Var.A2, g2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                    }
                    long j = xb8Var.f1;
                    int i = xb8Var.g2;
                    if (j >= 0) {
                        str = iif.k(gg7.w1(i).b2(Long.valueOf(xb8Var.f1)), true);
                    } else {
                        iqb O0 = gg7.w1(i).O0(Long.valueOf(-xb8Var.f1));
                        str = O0 != null ? O0.title : "";
                    }
                    xb8Var.A2.setText(pm.X2(rf6.a0(null, null, xb8Var.F1.g1 ? 2131743007 : 2131742929, str)));
                    xb8Var.A2.c(xb8Var.F1.getAudioVideoButtonContainer());
                    break;
                } else {
                    xb8Var.S0();
                    break;
                }
        }
    }

    @Override // m12
    public final boolean Z() {
        return false;
    }

    @Override // rpf
    public final int Z0(View view) {
        return cc9.v(view) + ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).bottomMargin;
    }

    @Override // li4, cz9
    public final void a(float f) {
        switch (this.a) {
            case 4:
                break;
            default:
                tla tlaVar = (tla) this.b;
                t7 t7Var = tlaVar.e0;
                wka[] wkaVarArr = tlaVar.b0;
                if (f != 1.0f || wkaVarArr[1].getVisibility() == 0) {
                    if (tlaVar.a1) {
                        wkaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                        wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth() - (wkaVarArr[0].getMeasuredWidth() * f));
                    } else {
                        wkaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                        wkaVarArr[1].setTranslationX((wkaVarArr[0].getMeasuredWidth() * f) - wkaVarArr[0].getMeasuredWidth());
                    }
                    tlaVar.a1(tlaVar.getTabProgress());
                    float W = tlaVar.W(f);
                    tlaVar.g0 = W;
                    tlaVar.i0.setVisibility((W == 0.0f || !tlaVar.q() || tlaVar.o0()) ? 4 : 0);
                    if (t7Var == null || tlaVar.q()) {
                        tlaVar.f0 = tlaVar.X(f);
                        tlaVar.R1();
                    } else {
                        tlaVar.setSearchItemVisibility(tlaVar.z0() ? 8 : 4);
                        tlaVar.f0 = 0.0f;
                    }
                    tlaVar.M1(false);
                    if (f == 1.0f) {
                        wka wkaVar = wkaVarArr[0];
                        wkaVarArr[0] = wkaVarArr[1];
                        wkaVarArr[1] = wkaVar;
                        wkaVar.setVisibility(8);
                        if (t7Var != null && tlaVar.o0 == 2) {
                            tlaVar.setSearchItemVisibility(tlaVar.z0() ? 8 : 4);
                        }
                        tlaVar.o0 = (byte) 0;
                        tlaVar.w1();
                        break;
                    }
                }
                break;
        }
    }

    @Override // rpf
    public final int a0() {
        return ((cc9) this.b).F();
    }

    @Override // vy1
    public final void a1(boolean z) {
        byte b = this.a;
    }

    @Override // cz9
    public final void b(int i, boolean z) {
        tla tlaVar = (tla) this.b;
        tlaVar.R0 = true;
        wka[] wkaVarArr = tlaVar.b0;
        if (wkaVarArr[0].y == i) {
            return;
        }
        uja ujaVar = tlaVar.P;
        if (ujaVar != null && i == 8) {
            ujaVar.b.h(1.0f, 0);
        }
        wka wkaVar = wkaVarArr[1];
        wkaVar.y = i;
        wkaVar.setVisibility(0);
        tlaVar.k0();
        tlaVar.E1(true);
        tlaVar.a1 = z;
        tlaVar.Z0();
        tlaVar.m(!tlaVar.w0(i));
        tlaVar.M1(true);
    }

    @Override // vy1
    public final void b0() {
        byte b = this.a;
    }

    @Override // uhb
    public final int b1() {
        return 2;
    }

    @Override // li4
    public final boolean c() {
        return !((rq7) this.b).Q;
    }

    @Override // jj2
    public final void c0() {
        do9 do9Var = (do9) this.b;
        do9Var.m0(do9Var.g0);
    }

    @Override // vy1
    public final void c1(int i, int i2, int i3, long j, long j2, boolean z) {
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                boolean z2 = false;
                if (xb8Var.n2 == null && CameraView.isCameraAllowed()) {
                    xb8Var.n2 = new s(xb8Var.getContext(), new ab8(xb8Var), xb8Var.f0, false);
                    xb8Var.addView(xb8Var.n2, Math.min(xb8Var.indexOfChild(xb8Var.F1.getRecordCircle()), xb8Var.indexOfChild(xb8Var.F1.G2)), g2i.e(-1, -1, 51));
                }
                s sVar = xb8Var.n2;
                if (sVar != null) {
                    if (i != 0) {
                        if (i != 1 && i != 3 && i != 4) {
                            if (i == 2) {
                                z2 = true;
                            } else if (i != 5) {
                            }
                            sVar.l(z2);
                            break;
                        } else {
                            sVar.K(i, i2, i3, j, j2, z);
                            break;
                        }
                    } else {
                        sVar.O();
                        break;
                    }
                }
                break;
        }
    }

    @Override // fk9
    public final void d(gk9 gk9Var) {
        yl9 yl9Var = ((cq9) this.b).H;
        if (yl9Var != null) {
            om9 om9Var = yl9Var.a;
            om9Var.r4(gk9Var);
            om9Var.s3.D(gk9Var, true);
        }
    }

    @Override // ne8
    public final void d0(int i, boolean z, boolean z2) {
        ad8 ad8Var = (ad8) this.b;
        ad8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        ad8Var.f0(ad8Var.b, ad8Var.c, z2, i);
    }

    @Override // jj2
    public final boolean d1() {
        return true;
    }

    @Override // ne8
    public final boolean e() {
        return true;
    }

    @Override // vy1
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // vy1
    public final void e1() {
        byte b = this.a;
    }

    @Override // li4, cz9
    public final void f() {
        int a;
        switch (this.a) {
            case 4:
                ((rq7) this.b).v();
                break;
            default:
                tla tlaVar = (tla) this.b;
                tlaVar.R0 = true;
                tlaVar.w();
                wka[] wkaVarArr = tlaVar.b0;
                int i = wkaVarArr[0].y;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            a = pm.M(100.0f);
                        } else if (i != 4) {
                            a = i != 5 ? pm.M(58.0f) : pm.M(60.0f);
                        }
                    }
                    a = pm.M(56.0f);
                } else {
                    a = xla.a(1);
                }
                wka wkaVar = wkaVarArr[0];
                int i2 = wkaVar.y;
                wja wjaVar = wkaVar.s;
                if ((i2 == 0 ? (wjaVar.K0() / tlaVar.f1[0]) * a : wjaVar.K0() * a) < wkaVarArr[0].h.getMeasuredHeight() * 1.2f) {
                    wkaVarArr[0].h.E0(0);
                    break;
                } else {
                    vz6 vz6Var = wkaVarArr[0].x;
                    vz6Var.b = 1;
                    vz6Var.d(0, 0, false, false);
                    break;
                }
                break;
        }
    }

    @Override // vy1
    public final void f0() {
        byte b = this.a;
    }

    @Override // vy1
    public final void f1() {
        byte b = this.a;
    }

    @Override // q2a
    public final void g(float f) {
        fj9 fj9Var = (fj9) this.b;
        z77 z77Var = fj9Var.T;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(fj9Var.T, f);
    }

    @Override // uhb
    public final /* synthetic */ khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override // vy1
    public final void g1() {
        switch (this.a) {
            case 9:
                ((xb8) this.b).D0();
                break;
        }
    }

    @Override // i38
    public final float get() {
        sdb sdbVar = (sdb) this.b;
        c21 currentBrush = sdbVar.s0.getCurrentBrush();
        int i = sdbVar.l1;
        return currentBrush == null ? jc8.e(i).i : jc8.e(i).f(String.valueOf(c21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // jj2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // q2a
    public final void h(float f) {
        z77 z77Var = ((fj9) this.b).T;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
    }

    @Override // vy1
    public final void h0() {
        byte b = this.a;
    }

    @Override // vy1
    public final void i() {
        byte b = this.a;
    }

    @Override // jj2
    public final void i0() {
        do9 do9Var = (do9) this.b;
        do9Var.m0(null);
        do9Var.g0 = null;
    }

    @Override // vy1
    public final void j() {
        byte b = this.a;
    }

    @Override // fk9
    public final boolean j0(gk9 gk9Var) {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var == null || (hm0Var = cq9Var.y) == null) {
            return false;
        }
        return yl9Var.a.d4(hm0Var, false);
    }

    public final void j1() {
        wu1 wu1Var;
        iqb iqbVar;
        pe8 pe8Var = (pe8) ((st) this.b).e;
        if (!pe8Var.M || (wu1Var = pe8Var.Y) == null || (iqbVar = wu1Var.e) == null || gd2.N(iqbVar) || !iqbVar.slowmode_enabled || pe8Var.a0 == 2) {
            return;
        }
        sk.r0(pe8Var, rf6.M0(2131744802, null), rf6.M0(2131744795, null), null);
        if (pe8Var.a0 == 1) {
            pe8Var.a0 = (byte) 2;
        }
    }

    @Override // li4
    public final boolean k(oi4 oi4Var) {
        return false;
    }

    @Override // fk9
    public final void k0() {
        hm0 hm0Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var == null || (hm0Var = cq9Var.y) == null) {
            return;
        }
        yl9Var.a.d4(hm0Var, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05d9 A[Catch: dh2 | rq4 -> 0x066a, TryCatch #3 {dh2 | rq4 -> 0x066a, blocks: (B:295:0x05bf, B:296:0x05d5, B:298:0x05d9, B:299:0x05dc, B:301:0x05e0, B:303:0x05ea, B:305:0x05f0, B:310:0x05f5), top: B:294:0x05bf }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c27 k1(e17 e17Var) {
        int i;
        ek4 ek4Var;
        ek4 ek4Var2;
        ek4 ek4Var3;
        float f;
        float f2;
        uk ukVar;
        float f3;
        float f4;
        float f5;
        byte b;
        si9[] si9VarArr;
        dh2 dh2Var;
        il0 il0Var;
        int i2;
        la3 la3Var;
        int i3;
        jri jriVar;
        c27 c27Var;
        ArrayList arrayList;
        String str;
        int i4;
        double d;
        double abs;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        tm6 tm6Var = (tm6) this.b;
        il0 il0Var2 = (il0) e17Var.c;
        if (il0Var2 == null) {
            il0Var2 = ((f17) e17Var.b).G();
            e17Var.c = il0Var2;
        }
        dig digVar = new dig(il0Var2);
        int i11 = 0;
        gk4 gk4Var = new gk4(il0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) gk4Var.d;
        int i12 = il0Var2.b;
        int i13 = il0Var2.a;
        int i14 = (i12 * 3) / 388;
        int i15 = 3;
        if (i14 < 3) {
            i14 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i16 = i14 - 1;
        boolean z = false;
        while (true) {
            char c2 = c;
            int i17 = -1;
            i = i15;
            int i18 = 4;
            if (i16 >= i12 || z) {
                break;
            }
            int i19 = i11;
            int c3 = il0Var2.c(i11, i16, i11);
            int i20 = i19;
            while (true) {
                if (c3 < i13) {
                    int c4 = il0Var2.c(c3, i16, i17);
                    iArr[i19] = c4 - c3;
                    if (i19 != i18) {
                        i5 = i18;
                        i6 = i20;
                        if (c4 != i13) {
                            i7 = i19 + 1;
                            int c5 = il0Var2.c(c4, i16, i6);
                            iArr[i7] = c5 - c4;
                            i19 = i7 + 1;
                            c3 = c5;
                            i18 = i5;
                            i17 = -1;
                            i20 = 0;
                        }
                    } else if (c4 == i13) {
                        if (gk4.t(iArr) && gk4Var.z(i16, i13, iArr)) {
                            i14 = iArr[i20];
                            if (gk4Var.b) {
                                z = gk4Var.A();
                            }
                        }
                    } else if (gk4.t(iArr) && gk4Var.z(i16, c4, iArr)) {
                        if (!gk4Var.b) {
                            if (arrayList2.size() > 1) {
                                int size = arrayList2.size();
                                int i21 = i20;
                                ek4 ek4Var4 = null;
                                while (true) {
                                    if (i21 >= size) {
                                        i8 = i18;
                                        i9 = 2;
                                        i10 = i20;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i21);
                                    i21++;
                                    i8 = i18;
                                    ek4 ek4Var5 = (ek4) obj;
                                    int i22 = size;
                                    if (ek4Var5.d >= 2) {
                                        if (ek4Var4 != null) {
                                            gk4Var.b = true;
                                            i9 = 2;
                                            i10 = ((int) (Math.abs(ek4Var4.a - ek4Var5.a) - Math.abs(ek4Var4.b - ek4Var5.b))) / 2;
                                            break;
                                        }
                                        ek4Var4 = ek4Var5;
                                    }
                                    i18 = i8;
                                    size = i22;
                                }
                            } else {
                                i8 = i18;
                                i10 = i20;
                                i9 = 2;
                            }
                            if (i10 > iArr[i9]) {
                                i16 += (i10 - r8) - 2;
                                i14 = i9;
                                break;
                            }
                        } else {
                            z = gk4Var.A();
                            i8 = i18;
                            i9 = 2;
                        }
                        int i23 = i20;
                        i19 = i23;
                        i20 = i19;
                        c3 = il0Var2.c(c4, i16, i23);
                        i14 = i9;
                        i18 = i8;
                        i17 = -1;
                    } else {
                        i5 = i18;
                        i6 = i20;
                        iArr[i6] = iArr[2];
                        iArr[1] = iArr[i];
                        iArr[2] = iArr[i5];
                        i7 = i;
                        int c52 = il0Var2.c(c4, i16, i6);
                        iArr[i7] = c52 - c4;
                        i19 = i7 + 1;
                        c3 = c52;
                        i18 = i5;
                        i17 = -1;
                        i20 = 0;
                    }
                }
            }
            i16 += i14;
            c = c2;
            i15 = i;
            i11 = 0;
        }
        int size2 = arrayList2.size();
        if (size2 < i) {
            throw fs7.a();
        }
        int size3 = arrayList2.size();
        int i24 = 0;
        int i25 = 0;
        while (i25 < size3) {
            Object obj2 = arrayList2.get(i25);
            i25++;
            if (((ek4) obj2).d >= 2) {
                i24++;
            }
        }
        if (i24 >= 3 || size2 > 25) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((ek4) it.next()).d < 2) {
                    it.remove();
                }
            }
        }
        Collections.sort(arrayList2, gk4.f);
        ek4[] ek4VarArr = new ek4[3];
        int i26 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i27 = 2; i26 < arrayList2.size() - i27; i27 = 2) {
            ek4 ek4Var6 = (ek4) arrayList2.get(i26);
            float f6 = ek4Var6.c;
            i26++;
            int i28 = i26;
            while (i28 < arrayList2.size() - 1) {
                ek4 ek4Var7 = (ek4) arrayList2.get(i28);
                double Y = gk4.Y(ek4Var6, ek4Var7);
                i28++;
                for (int i29 = i28; i29 < arrayList2.size(); i29++) {
                    ek4 ek4Var8 = (ek4) arrayList2.get(i29);
                    if (ek4Var8.c <= 1.4f * f6) {
                        double Y2 = gk4.Y(ek4Var7, ek4Var8);
                        double Y3 = gk4.Y(ek4Var6, ek4Var8);
                        if (Y < Y2) {
                            if (Y2 <= Y3) {
                                Y3 = Y2;
                                Y2 = Y3;
                            } else if (Y >= Y3) {
                                d = Y3;
                                Y3 = Y;
                                abs = Math.abs(Y2 - (d * 2.0d)) + Math.abs(Y2 - (Y3 * 2.0d));
                                if (abs >= d2) {
                                    ek4VarArr[0] = ek4Var6;
                                    ek4VarArr[1] = ek4Var7;
                                    ek4VarArr[2] = ek4Var8;
                                    d2 = abs;
                                }
                            }
                            d = Y;
                            abs = Math.abs(Y2 - (d * 2.0d)) + Math.abs(Y2 - (Y3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (Y2 < Y3) {
                                d = Y2;
                                if (Y < Y3) {
                                    Y2 = Y3;
                                    Y3 = Y;
                                    abs = Math.abs(Y2 - (d * 2.0d)) + Math.abs(Y2 - (Y3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = Y3;
                                Y3 = Y2;
                            }
                            Y2 = Y;
                            abs = Math.abs(Y2 - (d * 2.0d)) + Math.abs(Y2 - (Y3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw fs7.a();
        }
        float a = si9.a(ek4VarArr[0], ek4VarArr[1]);
        float a2 = si9.a(ek4VarArr[1], ek4VarArr[2]);
        float a3 = si9.a(ek4VarArr[0], ek4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            ek4Var = ek4VarArr[0];
            ek4Var2 = ek4VarArr[1];
            ek4Var3 = ek4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            ek4Var = ek4VarArr[2];
            ek4Var2 = ek4VarArr[0];
            ek4Var3 = ek4VarArr[1];
        } else {
            ek4Var = ek4VarArr[1];
            ek4Var2 = ek4VarArr[0];
            ek4Var3 = ek4VarArr[2];
        }
        float f7 = ek4Var.a;
        float f8 = ek4Var.b;
        if (dd8.u(ek4Var2.a, f7, ek4Var3.b - f8, (ek4Var2.b - f8) * (ek4Var3.a - f7)) < 0.0f) {
            ek4 ek4Var9 = ek4Var3;
            ek4Var3 = ek4Var2;
            ek4Var2 = ek4Var9;
        }
        ek4VarArr[0] = ek4Var2;
        ek4VarArr[1] = ek4Var;
        ek4VarArr[2] = ek4Var3;
        float l2 = digVar.l2(ek4Var, ek4Var3);
        float f9 = ek4Var.a;
        float f10 = ek4Var3.b;
        float f11 = ek4Var3.a;
        float l22 = digVar.l2(ek4Var, ek4Var2);
        float f12 = ek4Var2.b;
        float f13 = ek4Var2.a;
        float f14 = (l22 + l2) / 2.0f;
        if (Float.isNaN(f14) || f14 < 1.0f) {
            throw fs7.a();
        }
        float a4 = si9.a(ek4Var, ek4Var3) / f14;
        int i30 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = si9.a(ek4Var, ek4Var2) / f14;
        int i31 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i30) / 2;
        int i32 = i31 + 7;
        int i33 = i32 & 3;
        if (i33 == 0) {
            i32 = i31 + 8;
        } else if (i33 == 2) {
            i32 = i31 + 6;
        } else if (i33 == 3) {
            i32 = i31 + 5;
        }
        int i34 = i32;
        int[] iArr2 = ilf.e;
        if (i34 % 4 != 1) {
            throw rq4.a();
        }
        try {
            ilf c6 = ilf.c((i34 - 17) / 4);
            int i35 = (c6.a << 2) + 10;
            if (c6.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i35);
                int A = (int) of4.A(f15, f9, f17, f9);
                int A2 = (int) of4.A(f16, f8, f17, f8);
                f = f9;
                for (int i36 = 4; i36 <= 16; i36 <<= 1) {
                    try {
                        ukVar = digVar.m2(f14, i36, A, A2);
                        break;
                    } catch (fs7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            ukVar = null;
            float f18 = i34 - 3.5f;
            if (ukVar != null) {
                f3 = ukVar.a;
                f4 = ukVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = ek4Var.a;
            float f21 = ek4Var.b;
            float f22 = ek4Var3.a;
            float f23 = ek4Var3.b;
            float f24 = ek4Var2.a;
            float f25 = ek4Var2.b;
            lc8 a6 = lc8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            uk ukVar2 = ukVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            lc8 a7 = lc8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i34 <= 0 || i34 <= 0) {
                throw fs7.a();
            }
            il0 il0Var3 = new il0(i34, i34);
            int[] iArr3 = il0Var3.d;
            int i37 = il0Var3.c;
            int i38 = i34 << 1;
            ek4 ek4Var10 = ek4Var;
            float[] fArr = new float[i38];
            int i39 = 0;
            while (i39 < i34) {
                int i40 = i34;
                float f65 = i39 + 0.5f;
                float f66 = (f51 * f65) + f52;
                int i41 = i39;
                float f67 = (f57 * f65) + f58;
                float f68 = (f63 * f65) + f64;
                ek4 ek4Var11 = ek4Var2;
                int i42 = i38 - 1;
                ek4 ek4Var12 = ek4Var3;
                float f69 = f52;
                float f70 = 0.5f;
                int i43 = 0;
                while (i43 < i42) {
                    int i44 = i43;
                    float f71 = 1.0f / ((f62 * f70) + f68);
                    fArr[i44] = loa.A(f50, f70, f66, f71);
                    fArr[i44 + 1] = loa.A(f56, f70, f67, f71);
                    i43 = i44 + 2;
                    f70 += 1.0f;
                }
                int i45 = il0Var2.b;
                int i46 = 0;
                boolean z2 = true;
                while (i46 < i42 && z2) {
                    int i47 = (int) fArr[i46];
                    int i48 = i46 + 1;
                    int i49 = i46;
                    int i50 = (int) fArr[i48];
                    int i51 = i42;
                    if (i47 < -1 || i47 > i13 || i50 < -1 || i50 > i45) {
                        throw fs7.a();
                    }
                    if (i47 == -1) {
                        fArr[i49] = 0.0f;
                    } else if (i47 == i13) {
                        fArr[i49] = i13 - 1;
                    } else {
                        z2 = false;
                        if (i50 != -1) {
                            fArr[i48] = 0.0f;
                        } else if (i50 == i45) {
                            fArr[i48] = i45 - 1;
                        } else {
                            i46 = i49 + 2;
                            i42 = i51;
                        }
                        z2 = true;
                        i46 = i49 + 2;
                        i42 = i51;
                    }
                    z2 = true;
                    if (i50 != -1) {
                    }
                    z2 = true;
                    i46 = i49 + 2;
                    i42 = i51;
                }
                int i52 = i38 - 2;
                boolean z3 = true;
                while (i52 >= 0 && z3) {
                    int i53 = (int) fArr[i52];
                    int i54 = i52 + 1;
                    int i55 = (int) fArr[i54];
                    int i56 = i52;
                    if (i53 < -1 || i53 > i13 || i55 < -1 || i55 > i45) {
                        throw fs7.a();
                    }
                    if (i53 == -1) {
                        fArr[i56] = 0.0f;
                    } else if (i53 == i13) {
                        fArr[i56] = i13 - 1;
                    } else {
                        z3 = false;
                        if (i55 != -1) {
                            fArr[i54] = 0.0f;
                        } else if (i55 == i45) {
                            fArr[i54] = i45 - 1;
                        } else {
                            i52 = i56 - 2;
                        }
                        z3 = true;
                        i52 = i56 - 2;
                    }
                    z3 = true;
                    if (i55 != -1) {
                    }
                    z3 = true;
                    i52 = i56 - 2;
                }
                int i57 = i41 * i37;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                while (i58 < i38) {
                    try {
                        int i61 = i38;
                        if (il0Var2.b((int) fArr[i58], (int) fArr[i58 + 1])) {
                            i59 |= 1 << i60;
                        }
                        if ((i60 & 31) == 31) {
                            iArr3[(i60 >>> 5) + i57] = i59;
                            i59 = 0;
                        }
                        i58 += 2;
                        i60++;
                        i38 = i61;
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw fs7.a();
                    }
                }
                int i62 = i38;
                if (i59 != 0) {
                    iArr3[i57 + ((i40 - 1) >>> 5)] = i59;
                }
                i39 = i41 + 1;
                i34 = i40;
                ek4Var2 = ek4Var11;
                ek4Var3 = ek4Var12;
                f52 = f69;
                i38 = i62;
            }
            ek4 ek4Var13 = ek4Var2;
            ek4 ek4Var14 = ek4Var3;
            if (ukVar2 == null) {
                b = 3;
                si9VarArr = new si9[]{ek4Var13, ek4Var10, ek4Var14};
            } else {
                b = 3;
                si9VarArr = new si9[]{ek4Var13, ek4Var10, ek4Var14, ukVar2};
            }
            si9[] si9VarArr2 = si9VarArr;
            gk4 gk4Var2 = new gk4(il0Var3, b);
            try {
                la3Var = tm6Var.w(gk4Var2);
            } catch (dh2 e) {
                dh2Var = e;
                e = null;
                try {
                    gk4Var2.P();
                    gk4Var2.d = null;
                    gk4Var2.e = null;
                    gk4Var2.b = true;
                    gk4Var2.O();
                    gk4Var2.N();
                    il0Var = (il0) gk4Var2.c;
                    i2 = 0;
                    while (i2 < il0Var.a) {
                        int i63 = i2 + 1;
                        for (int i64 = i63; i64 < il0Var.b; i64++) {
                            if (il0Var.b(i2, i64) != il0Var.b(i64, i2)) {
                                il0Var.a(i64, i2);
                                il0Var.a(i2, i64);
                            }
                        }
                        i2 = i63;
                    }
                    la3 w = tm6Var.w(gk4Var2);
                    w.e = new jri((byte) 25);
                    la3Var = w;
                    i3 = la3Var.f;
                    jriVar = la3Var.e;
                    if (jriVar != null) {
                    }
                    c27Var = new c27(la3Var.a, si9VarArr2);
                    arrayList = la3Var.b;
                    if (arrayList != null) {
                    }
                    str = la3Var.c;
                    if (str != null) {
                    }
                    if (i3 >= 0) {
                        c27Var.M(ri9.d, Integer.valueOf(i4));
                        c27Var.M(ri9.e, Integer.valueOf(i3));
                    }
                    c27Var.M(ri9.c, la3Var.d);
                    c27Var.M(ri9.f, "]Q" + ((int) la3Var.h));
                    return c27Var;
                } catch (dh2 | rq4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw dh2Var;
                }
            } catch (rq4 e2) {
                e = e2;
                dh2Var = null;
                gk4Var2.P();
                gk4Var2.d = null;
                gk4Var2.e = null;
                gk4Var2.b = true;
                gk4Var2.O();
                gk4Var2.N();
                il0Var = (il0) gk4Var2.c;
                i2 = 0;
                while (i2 < il0Var.a) {
                }
                la3 w2 = tm6Var.w(gk4Var2);
                w2.e = new jri((byte) 25);
                la3Var = w2;
                i3 = la3Var.f;
                jriVar = la3Var.e;
                if (jriVar != null) {
                }
                c27Var = new c27(la3Var.a, si9VarArr2);
                arrayList = la3Var.b;
                if (arrayList != null) {
                }
                str = la3Var.c;
                if (str != null) {
                }
                if (i3 >= 0) {
                }
                c27Var.M(ri9.c, la3Var.d);
                c27Var.M(ri9.f, "]Q" + ((int) la3Var.h));
                return c27Var;
            }
            i3 = la3Var.f;
            jriVar = la3Var.e;
            if (jriVar != null) {
                jriVar.getClass();
                if (si9VarArr2.length >= 3) {
                    si9 si9Var = si9VarArr2[0];
                    si9VarArr2[0] = si9VarArr2[2];
                    si9VarArr2[2] = si9Var;
                }
            }
            c27Var = new c27(la3Var.a, si9VarArr2);
            arrayList = la3Var.b;
            if (arrayList != null) {
                c27Var.M(ri9.a, arrayList);
            }
            str = la3Var.c;
            if (str != null) {
                c27Var.M(ri9.b, str);
            }
            if (i3 >= 0 && (i4 = la3Var.g) >= 0) {
                c27Var.M(ri9.d, Integer.valueOf(i4));
                c27Var.M(ri9.e, Integer.valueOf(i3));
            }
            c27Var.M(ri9.c, la3Var.d);
            c27Var.M(ri9.f, "]Q" + ((int) la3Var.h));
            return c27Var;
        } catch (IllegalArgumentException unused4) {
            throw rq4.a();
        }
    }

    @Override // fk9
    public final boolean l() {
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var == null || cq9Var.y == null) {
            return false;
        }
        return yl9Var.a.e5();
    }

    @Override // vy1
    public final void l0() {
        byte b = this.a;
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        x68 x68Var = (x68) this.b;
        if (x68Var.getParentActivity() == null || (s12Var = x68Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                s12Var.X(i);
                x68Var.Q1(i);
                return;
            }
            s12Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = x68Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = x68Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            ds6 ds6Var = (ds6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            gba gbaVar = new gba();
            String str = ds6Var.h;
            if (str != null) {
                gbaVar.c = str;
            } else {
                gbaVar.c = ds6Var.I;
            }
            arrayList.add(gbaVar);
            ds6Var.e();
        }
        x68Var.R1(arrayList);
    }

    @Override // vy1
    public final void m0(int i) {
        byte b = this.a;
    }

    @Override // vy1
    public final boolean n() {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // to4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(uo4 uo4Var, hx2 hx2Var) {
        f2 f2Var;
        int i;
        ew9 ew9Var;
        if (hx2Var instanceof f2) {
            f2Var = (f2) hx2Var;
            int i2 = f2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                f2Var.d = i2 - TLObject.FLAG_31;
                Object obj = f2Var.b;
                i = f2Var.d;
                fgf fgfVar = fgf.a;
                if (i != 0) {
                    x7i.b(obj);
                    ew9 ew9Var2 = new ew9(uo4Var, f2Var.getContext());
                    try {
                        f2Var.a = ew9Var2;
                        f2Var.d = 1;
                        try {
                            Object invoke = ((vu4) this.b).invoke(ew9Var2, f2Var);
                            dy2 dy2Var = dy2.a;
                            if (invoke != dy2Var) {
                                invoke = fgfVar;
                            }
                            if (invoke == dy2Var) {
                                return dy2Var;
                            }
                            ew9Var = ew9Var2;
                        } catch (Throwable th) {
                            th = th;
                            ew9Var = ew9Var2;
                            ew9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ew9Var = f2Var.a;
                    try {
                        x7i.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        ew9Var.releaseIntercepted();
                        throw th;
                    }
                }
                ew9Var.releaseIntercepted();
                return fgfVar;
            }
        }
        f2Var = new f2(this, hx2Var);
        Object obj2 = f2Var.b;
        i = f2Var.d;
        fgf fgfVar2 = fgf.a;
        if (i != 0) {
        }
        ew9Var.releaseIntercepted();
        return fgfVar2;
    }

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(l4gVar.j);
        paint.setAlpha(l4gVar.a);
        canvas.drawRect(l4gVar.b, paint);
    }

    public final xea o2(JSONObject jSONObject) {
        ofa qciVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            qciVar = new wii((byte) 18);
        } else {
            qciVar = new qci((byte) 27);
        }
        return qciVar.d((hsi) this.b, jSONObject);
    }

    @Override // kv9
    public final void onRejoinRequested() {
        pm.h3(new jj9(this, (byte) 14));
    }

    @Override // znf
    public final void onStateChanged(boolean z, int i) {
        ur8 ur8Var = (ur8) this.b;
        bof bofVar = ur8Var.y;
        if (bofVar == null) {
            return;
        }
        boolean c0 = bofVar.c0();
        tr8 tr8Var = ur8Var.Q;
        if (c0) {
            pm.h3(tr8Var);
        } else {
            pm.r(tr8Var);
        }
    }

    @Override // kv9
    public final void onStreamChannels(ArrayList arrayList) {
        pm.h3(new cj9(this, arrayList, (byte) 19));
    }

    @Override // znf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // znf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        wt9 wt9Var = ((ur8) this.b).x;
        if (wt9Var != null) {
            float f2 = i / i2;
            if (Math.abs(wt9Var.D0 - f2) >= 1.0E-4f) {
                wt9Var.D0 = f2;
                wt9Var.requestLayout();
            }
        }
    }

    @Override // jj2
    public final void p(float f, float f2) {
        do9 do9Var = (do9) this.b;
        co9 j0 = do9Var.j0(f, f2);
        co9 co9Var = do9Var.g0;
        if (j0 != co9Var) {
            co9Var = null;
        }
        do9Var.m0(co9Var);
    }

    @Override // vy1
    public final int q0() {
        switch (this.a) {
            case 9:
                return ((xb8) this.b).getHeight();
            default:
                return 0;
        }
    }

    @Override // vy1
    public final int r() {
        byte b = this.a;
        return 0;
    }

    @Override // vy1
    public final e0d r0() {
        switch (this.a) {
            case 9:
                return ((xb8) this.b).s1.a;
            default:
                return null;
        }
    }

    public final void r2(String str, Bitmap bitmap) {
        Integer num = (Integer) hx6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // fk9
    public final void s(int i, int i2) {
        dl9 dl9Var;
        cq9 cq9Var = (cq9) this.b;
        yl9 yl9Var = cq9Var.H;
        if (yl9Var == null || cq9Var.y == null || (dl9Var = yl9Var.a.U3) == null) {
            return;
        }
        dl9Var.f(i, i2);
    }

    @Override // vy1
    public final boolean s0(long j) {
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                wb8 wb8Var = xb8Var.s1;
                e0d e0dVar = wb8Var.a;
                if (e0dVar != null && (e0dVar.media instanceof ngc)) {
                    oke okeVar = new oke();
                    okeVar.call = ((ngc) wb8Var.a.media).call;
                    okeVar.send_as = gg7.w1(xb8Var.g2).n1(j);
                    ConnectionsManager.getInstance(xb8Var.g2).sendRequest(okeVar, null);
                    id6 id6Var = xb8Var.n0.E0;
                    if (id6Var != null) {
                        bnc C1 = gg7.w1(xb8Var.g2).C1(j);
                        tyb tybVar = id6Var.s;
                        if (tybVar != null) {
                            tybVar.flags = TLObject.setFlag(tybVar.flags, TLObject.FLAG_21, true);
                            id6Var.s.default_send_as = C1;
                        }
                    }
                    xb8Var.b0(true);
                    xb8Var.F1.Q2(true);
                    xb8Var.F1.R(true);
                    xb8Var.W0(false);
                }
                return true;
            default:
                return false;
        }
    }

    public final void s2(long j, String str) {
        Integer num = (Integer) hx6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.b).putLong(str, j);
        } else {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // vy1
    public final bnc t() {
        id6 id6Var;
        switch (this.a) {
            case 9:
                efb efbVar = ((xb8) this.b).n0;
                if (efbVar == null || (id6Var = efbVar.E0) == null) {
                    return null;
                }
                if (id6Var.s == null ? false : !r0.messages_enabled) {
                    return null;
                }
                return id6Var.l();
            default:
                return null;
        }
    }

    @Override // vnf
    public final void t0(boolean z, float[] fArr) {
        ((i2a) this.b).a0.d(z, fArr);
    }

    public final void t2(String str, u79 u79Var) {
        Rating rating;
        float f = u79Var.b;
        Integer num = (Integer) hx6.c.get(str);
        if (num != null && num.intValue() != 3) {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = u79Var.c;
        if (rating2 == null) {
            boolean b = u79Var.b();
            int i = u79Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        u79Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        u79Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, u79Var.a());
                        u79Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !u79Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        u79Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            u79Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override // vy1
    public final void u() {
        byte b = this.a;
    }

    @Override // li4
    public final int u0(int i) {
        return 0;
    }

    public final void u2(String str, String str2) {
        Integer num = (Integer) hx6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // vy1
    public final void v(float f) {
        byte b = this.a;
    }

    @Override // vy1
    public final boolean v0() {
        switch (this.a) {
            case 9:
                s sVar = ((xb8) this.b).n2;
                if (sVar == null || !sVar.z()) {
                }
                break;
        }
        return false;
    }

    public final void v2(CharSequence charSequence, String str) {
        Integer num = (Integer) hx6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        } else {
            qf6.j(zo6.o("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // ne8
    public final void w() {
        ad8 ad8Var = (ad8) this.b;
        int size = ad8Var.b.size();
        wb wbVar = ad8Var.W;
        if (size != 0) {
            wbVar.invalidate();
            ad8Var.i0(true);
        } else {
            wbVar.setPivotX(0.0f);
            ad8Var.W.setPivotY(0.0f);
            ad8Var.i0(false);
        }
    }

    @Override // vy1
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.H2 == null) {
                    xa8 xa8Var = new xa8(xb8Var, xb8Var.getContext(), xb8Var.f1, xb8Var.n0.f, xb8Var.f0);
                    xb8Var.H2 = xa8Var;
                    xa8Var.p(new ya8(xb8Var));
                    xb8Var.addView(xb8Var.H2, g2i.e(-1, -1, 83));
                }
                if (xb8Var.H2.getAdapter() != null) {
                    xb8Var.H2.setDialogId(xb8Var.f1);
                    boolean z3 = xb8Var.s1.f;
                    xa8 xa8Var2 = xb8Var.H2;
                    if (z3) {
                        d57 adapter = xa8Var2.getAdapter();
                        if (adapter.n0 == 0 && adapter.y0 == 0 && adapter.x0 == 0 && adapter.I0 == 0) {
                            adapter.A0 = null;
                            adapter.J = null;
                            ArrayList arrayList = adapter.E0;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            ArrayList arrayList2 = adapter.V;
                            if (arrayList2 != null) {
                                arrayList2.clear();
                            }
                            adapter.X = null;
                            adapter.Y = null;
                            ArrayList arrayList3 = adapter.y;
                            if (arrayList3 != null) {
                                arrayList3.clear();
                            }
                            ArrayList arrayList4 = adapter.M;
                            if (arrayList4 != null) {
                                arrayList4.clear();
                            }
                            ArrayList arrayList5 = adapter.N;
                            if (arrayList5 != null) {
                                arrayList5.clear();
                            }
                            ArrayList arrayList6 = adapter.Q;
                            if (arrayList6 != null) {
                                arrayList6.clear();
                            }
                            ArrayList arrayList7 = adapter.R;
                            if (arrayList7 != null) {
                                arrayList7.clear();
                            }
                            adapter.f();
                        }
                    } else {
                        d57 adapter2 = xa8Var2.getAdapter();
                        gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1));
                        iqb O0 = gg7.w1(xb8Var.g2).O0(Long.valueOf(-xb8Var.f1));
                        adapter2.getClass();
                        adapter2.p0 = O0;
                        xb8Var.H2.getAdapter().U(charSequence, xb8Var.F1.getCursorPosition(), null, false, false);
                    }
                }
                xb8Var.invalidate();
                break;
        }
    }

    public final void w2(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // m12
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override // vy1
    public final void x0() {
        switch (this.a) {
            case 9:
                s sVar = ((xb8) this.b).n2;
                if (sVar != null) {
                    sVar.Z();
                    break;
                }
                break;
        }
    }

    @Override // i38
    public final void x1(float f) {
        sdb sdbVar = (sdb) this.b;
        jc8.e(sdbVar.l1).k(String.valueOf(c21.a.indexOf(sdbVar.s0.getCurrentBrush())), f);
        kjb kjbVar = sdbVar.g1;
        kjbVar.c = f;
        sdbVar.y0(kjbVar, null, false);
    }

    @Override // ne8
    public final void y(Editable editable) {
        ad8 ad8Var = (ad8) this.b;
        jw3 jw3Var = ad8Var.S;
        ad8Var.a = editable;
        jw3Var.setText(editable);
    }

    @Override // vy1
    public final boolean y0() {
        s8d b2;
        switch (this.a) {
            case 9:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.f1 < 0 || (b2 = gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1))) == null || iif.D(b2) || b2.bot) {
                }
                break;
        }
        return false;
    }

    @Override // vy1
    public final void z(boolean z) {
        byte b = this.a;
    }

    @Override // vy1
    public final void z0() {
        switch (this.a) {
            case 9:
                ((xb8) this.b).B0();
                break;
        }
    }

    @Override // znf
    public final void onRenderedFirstFrame() {
    }

    private final void A1() {
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void E1() {
    }

    private final void F1() {
    }

    private final void H1() {
    }

    private final void I1() {
    }

    private final void J1() {
    }

    private final void K1() {
    }

    private final void L1() {
    }

    private final void M1() {
    }

    private final void N1() {
    }

    private final void P1() {
    }

    private final void Q1() {
    }

    private final void S1() {
    }

    private final void T1() {
    }

    private final void U1() {
    }

    private final void V1() {
    }

    private final void W1() {
    }

    private final void c2() {
    }

    private final void d2() {
    }

    private final void m1() {
    }

    private final void m2() {
    }

    private final void n1() {
    }

    private final void n2() {
    }

    private final void o1() {
    }

    private final void p1() {
    }

    private final void p2() {
    }

    private final void q2() {
    }

    private final void r1() {
    }

    private final void s1() {
    }

    private final void w1() {
    }

    private final void x2() {
    }

    private final void y1() {
    }

    private final void y2() {
    }

    private final void z1() {
    }

    private final void z2() {
    }

    @Override // q88
    public final void Q() {
    }

    @Override // ne8
    public final void S() {
    }

    @Override // m12
    public final void n0() {
    }

    @Override // uhb
    public final void reset() {
    }

    private final void R1(float f) {
    }

    private final void X1(boolean z) {
    }

    private final void Y1(boolean z) {
    }

    private final void Z1(boolean z) {
    }

    private final void a2(boolean z) {
    }

    private final void e2(CharSequence charSequence) {
    }

    private final void f2(CharSequence charSequence) {
    }

    private final void g2(boolean z) {
    }

    private final void h1(float f) {
    }

    private final void h2(boolean z) {
    }

    private final void i1(float f) {
    }

    private final void k2(int i) {
    }

    private final void l2(int i) {
    }

    private final void t1(int i) {
    }

    private final void u1(int i) {
    }

    @Override // li4
    public final void G(int i) {
    }

    @Override // m12
    public final void I0(Object obj) {
    }

    @Override // m12
    public final void V(s8d s8dVar) {
    }

    @Override // q88
    public final void Y(led ledVar) {
    }

    @Override // znf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override // znf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // znf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // znf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    private final void q1(float f, int i) {
    }

    @Override // znf
    public final void onError(bof bofVar, Exception exc) {
    }

    @Override // li4
    public final void p0(int i, int i2) {
    }

    public /* synthetic */ fx6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ fx6(byte b, boolean z) {
        this.a = b;
    }

    private final void b2(CharSequence charSequence, boolean z, boolean z2) {
    }

    private final void i2(View view, CharSequence charSequence, boolean z) {
    }

    private final void j2(View view, CharSequence charSequence, boolean z) {
    }

    @Override // jj2
    public final void S0(View view, float f, float f2) {
    }

    @Override // jj2
    public final void m(View view, float f, float f2) {
    }

    @Override // jj2
    public final void q(View view, float f, float f2) {
    }

    private final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
