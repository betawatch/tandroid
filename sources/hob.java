// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hob(Runnable[] runnableArr, kx0 kx0Var) {
        this.a = (byte) 1;
        this.c = runnableArr;
        this.b = kx0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x038a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        md4 md4Var;
        el8 el8Var;
        u40 u40Var;
        lm9 lm9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) obj;
                if (!((kx0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                kx0 kx0Var = (kx0) obj2;
                ((Runnable[]) obj)[0] = null;
                ((hob) kx0Var.d).run();
                iob iobVar = (iob) kx0Var.e;
                if (iobVar != null) {
                    iobVar.J();
                    break;
                }
                break;
            case 2:
                job jobVar = (job) obj2;
                View view = (View) obj;
                jobVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                v61 v61Var = jobVar.H;
                if (v61Var != null) {
                    v61Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                jobVar.N = false;
                jobVar.e();
                break;
            case 3:
                xob xobVar = (xob) obj2;
                ni6 ni6Var = (ni6) obj;
                ni6 ni6Var2 = xobVar.a;
                if (ni6Var == ni6Var2 && ni6Var2 != null) {
                    CharacterStyle characterStyle = ni6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        yob yobVar = xobVar.v;
                        ji6 ji6Var = xobVar.c;
                        Objects.requireNonNull(ji6Var);
                        yobVar.O.H((URLSpan) characterStyle, yobVar, new ibb((Object) ji6Var, (byte) 20));
                        xobVar.a = null;
                        break;
                    }
                }
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                if (!((ppb) obj2).h) {
                    runnable2.run();
                    break;
                }
                break;
            case 5:
                aqb aqbVar = (aqb) obj2;
                TLObject tLObject = (TLObject) obj;
                aqbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    aqbVar.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    for (int i = 0; i < vector.objects.size(); i++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i);
                        TLRPC.Document document = stickerSetCovered.cover;
                        if (document == null && !stickerSetCovered.covers.isEmpty()) {
                            document = stickerSetCovered.covers.get(0);
                        }
                        if (document == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document.id;
                            tL_inputDocument.access_hash = document.access_hash;
                            tL_inputDocument.file_reference = document.file_reference;
                            aqbVar.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 6:
                oqb oqbVar = (oqb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    ep7.s1(oqbVar.a).k4(webpagepreview.users, false);
                    ep7.s1(oqbVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            oqbVar.a2 = webPage;
                            if (oqb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = oqbVar.a2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                oqbVar.Z1 = j;
                                oqbVar.a2 = null;
                                oqbVar.b2 = j != 0;
                                md4Var = oqbVar.R1;
                                if (md4Var != null) {
                                    md4Var.O(true);
                                    break;
                                }
                            } else {
                                oqbVar.Z1 = 0L;
                            }
                        } else {
                            oqbVar.a2 = null;
                            oqbVar.Z1 = 0L;
                        }
                        j = 0;
                        oqbVar.b2 = j != 0;
                        md4Var = oqbVar.R1;
                        if (md4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                oqbVar.b2 = j != 0;
                md4Var = oqbVar.R1;
                if (md4Var != null) {
                }
                break;
            case 7:
                oqb oqbVar2 = (oqb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) oqbVar2.getContext().getSystemService("clipboard");
                mz3 mz3Var = oqbVar2.S1.d;
                r3 = ((TextUtils.isEmpty(mz3Var.getText()) || TextUtils.equals(mz3Var.getText(), "https://") || TextUtils.isEmpty(mz3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                wz8.u(textView.animate().alpha(r3 != 0 ? 1.0f : 0.0f).scaleX(r3 != 0 ? 1.0f : 0.7f).scaleY(r3 == 0 ? 0.7f : 1.0f), i83.h, 300L);
                break;
            case 8:
                rqb rqbVar = (rqb) obj2;
                pr5 pr5Var = (pr5) obj;
                rqbVar.d.removeView(pr5Var);
                if (pr5Var == rqbVar.c) {
                    rqbVar.b = null;
                    rqbVar.invalidate();
                    rqbVar.b(false);
                    break;
                }
                break;
            case 9:
                urb urbVar = (urb) obj2;
                HashMap h0 = ((sr7) obj).h0();
                if (!h0.isEmpty()) {
                    cm.f3(new hob(urbVar, h0, (byte) 10));
                    break;
                }
                break;
            case 10:
                urb urbVar2 = (urb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = urbVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    urbVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 11:
                f71 f71Var = (f71) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (f71Var != null) {
                    f71Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 12:
                qtb qtbVar = (qtb) obj2;
                qtbVar.d(false);
                cm.r(qtbVar.k2);
                qtbVar.k2 = null;
                qtbVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 13:
                ((hob) obj).run();
                ((qtb) obj2).p0();
                break;
            case 14:
                jub jubVar = (jub) obj;
                kub kubVar = ((bub) obj2).d;
                xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (el8Var = currentPeerView.G0) != null && (u40Var = kubVar.J0) != null && ((jub) u40Var.c) == jubVar) {
                    el8Var.invalidate();
                    break;
                }
                break;
            case 15:
                ep7.s1(((cxb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
            case 16:
                ((gp3) obj2).a((TLRPC.Chat) obj);
                break;
            case 17:
                i6c i6cVar = (i6c) obj2;
                i6cVar.b((File) obj, i6cVar.l0);
                cm.f3(new vs4(i6cVar, r3));
                break;
            case 18:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                j6c.w = str;
                if (str == null) {
                    j6c.w = String.format("(%.06f, %.06f)", Double.valueOf(j6c.x), Double.valueOf(j6c.y));
                }
                j6c.u1();
                bn9 bn9Var = themeActivity.b;
                if (bn9Var != null && (lm9Var = (lm9) bn9Var.N(themeActivity.c0)) != null) {
                    View view2 = lm9Var.a;
                    if (view2 instanceof z4c) {
                        ((z4c) view2).c(on6.M0(2131753767, "AutoNightUpdateLocation"), j6c.w, false, false);
                        break;
                    }
                }
                break;
            case 19:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view3 instanceof f3c) {
                    ((f3c) view3).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 20:
                f9c f9cVar = (f9c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (f9cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    f9cVar.F0.c(f9cVar.P0[0]);
                    break;
                }
                break;
            case 21:
                ((o9c) obj2).i0((TLRPC.TL_theme) obj);
                break;
            case 22:
                ((o9c) obj2).h0((String) obj);
                break;
            case 23:
                ((f) obj2).G1((i6c) obj);
                break;
            case 24:
                dbc dbcVar = (dbc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (dbcVar.k && !dbcVar.i) {
                    dbcVar.d.add(new cbc(dbcVar, bitmap));
                    dbcVar.k = false;
                    dbcVar.n.invalidate();
                    break;
                }
                break;
            case 25:
                cm.g((String) obj);
                ((ecc) obj2).b(true);
                break;
            case 26:
                cm.g(ug7.h0(((TLRPC.TodoItem) obj).title, false));
                ((ecc) obj2).b(true);
                break;
            case 27:
                khc khcVar = (khc) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    rr7 rr7Var = (rr7) arrayList.get(i2);
                    long j2 = -rr7Var.a;
                    cu6 cu6Var = (cu6) khcVar.b.f(j2);
                    if (cu6Var != null) {
                        cu6Var.l(rr7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) khcVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if ((khcVar.getMessagesController().B2(rr7Var.a) ? gl3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id) == rr7Var.b) {
                                arrayList2.remove(i3);
                                khcVar.getNotificationCenter().k(v18.A1, Long.valueOf(-j2), Long.valueOf(rr7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    khcVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 28:
                Bundle bundle = new Bundle();
                lic licVar = ((thc) obj2).b;
                bundle.putLong("dialog_id", -licVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                licVar.presentFragment(new za9(bundle, null));
                break;
            default:
                hic hicVar = (hic) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = hicVar.i0;
                lic licVar2 = hicVar.z0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = licVar2.b;
                    if (i4 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        hicVar.N();
                        if (!arrayList3.isEmpty()) {
                            hicVar.r0 = false;
                            hicVar.u0.b(0);
                        }
                        hicVar.L(str2);
                        break;
                    } else {
                        if (((eic) arrayList5.get(i4)).c != null && ((eic) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((eic) arrayList5.get(i4)).c);
                            ((eic) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
