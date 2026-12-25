// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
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
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class epb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ epb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0218  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        pe4 pe4Var;
        ql8 ql8Var;
        u50 u50Var;
        en9 en9Var;
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((gpb) obj2).j((ArrayList) obj);
                break;
            case 1:
                znb znbVar = (znb) obj;
                qs7 qs7Var = ((gpb) obj2).b;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    qs7Var.p(e, true);
                }
                cn.g3(new epb(znbVar, longSparseIntArray, b2));
                break;
            case 2:
                ((znb) obj2).a((LongSparseIntArray) obj);
                break;
            case 3:
                ((gpb) obj2).f((znb) obj);
                break;
            case 4:
                ((znb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 5:
                Runnable runnable = (Runnable) obj;
                if (!((iy0) obj2).b) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                iy0 iy0Var = (iy0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((epb) iy0Var.d).run();
                hpb hpbVar = (hpb) iy0Var.e;
                if (hpbVar != null) {
                    hpbVar.J();
                    break;
                }
                break;
            case 7:
                ipb ipbVar = (ipb) obj2;
                View view = (View) obj;
                ipbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                t71 t71Var = ipbVar.H;
                if (t71Var != null) {
                    t71Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                ipbVar.N = false;
                ipbVar.e();
                break;
            case 8:
                wpb wpbVar = (wpb) obj2;
                uj6 uj6Var = (uj6) obj;
                uj6 uj6Var2 = wpbVar.a;
                if (uj6Var == uj6Var2 && uj6Var2 != null) {
                    CharacterStyle characterStyle = uj6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        xpb xpbVar = wpbVar.v;
                        qj6 qj6Var = wpbVar.c;
                        Objects.requireNonNull(qj6Var);
                        xpbVar.O.H((URLSpan) characterStyle, xpbVar, new gab((Object) qj6Var, (byte) 25));
                        wpbVar.a = null;
                        break;
                    }
                }
                break;
            case 9:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                np1 np1Var = (np1) obj;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                np1Var.run();
                break;
            case 10:
                Runnable runnable2 = (Runnable) obj;
                if (!((rqb) obj2).i) {
                    runnable2.run();
                    break;
                }
                break;
            case 11:
                crb crbVar = (crb) obj2;
                TLObject tLObject = (TLObject) obj;
                crbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    crbVar.V0 = new ArrayList();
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
                            crbVar.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 12:
                srb srbVar = (srb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    cq7.w1(srbVar.a).p4(webpagepreview.users, false);
                    cq7.w1(srbVar.a).i4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            srbVar.a2 = webPage;
                            if (srb.X0(webPage)) {
                                TLRPC.WebPage webPage2 = srbVar.a2;
                                j = webPage2 == null ? 0L : webPage2.id;
                                srbVar.Z1 = j;
                                srbVar.a2 = null;
                                srbVar.b2 = j != 0;
                                pe4Var = srbVar.R1;
                                if (pe4Var != null) {
                                    pe4Var.O(true);
                                    break;
                                }
                            } else {
                                srbVar.Z1 = 0L;
                            }
                        } else {
                            srbVar.a2 = null;
                            srbVar.Z1 = 0L;
                        }
                        j = 0;
                        srbVar.b2 = j != 0;
                        pe4Var = srbVar.R1;
                        if (pe4Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                srbVar.b2 = j != 0;
                pe4Var = srbVar.R1;
                if (pe4Var != null) {
                }
                break;
            case 13:
                srb srbVar2 = (srb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) srbVar2.getContext().getSystemService("clipboard");
                s04 s04Var = srbVar2.S1.d;
                r3 = ((TextUtils.isEmpty(s04Var.getText()) || TextUtils.equals(s04Var.getText(), "https://") || TextUtils.isEmpty(s04Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                k09.u(textView.animate().alpha(r3 != 0 ? 1.0f : 0.0f).scaleX(r3 != 0 ? 1.0f : 0.7f).scaleY(r3 == 0 ? 0.7f : 1.0f), k93.h, 300L);
                break;
            case 14:
                vrb vrbVar = (vrb) obj2;
                ss5 ss5Var = (ss5) obj;
                vrbVar.d.removeView(ss5Var);
                if (ss5Var == vrbVar.c) {
                    vrbVar.b = null;
                    vrbVar.invalidate();
                    vrbVar.b(false);
                    break;
                }
                break;
            case 15:
                ysb ysbVar = (ysb) obj2;
                HashMap h0 = ((qs7) obj).h0();
                if (!h0.isEmpty()) {
                    cn.g3(new epb(ysbVar, h0, (byte) 16));
                    break;
                }
                break;
            case 16:
                ysb ysbVar2 = (ysb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = ysbVar2.I1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    ysbVar2.I1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 17:
                d81 d81Var = (d81) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (d81Var != null) {
                    d81Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 18:
                uub uubVar = (uub) obj2;
                uubVar.d(false);
                cn.r(uubVar.k2);
                uubVar.k2 = null;
                uubVar.W1 = false;
                ((Runnable) obj).run();
                break;
            case 19:
                ((epb) obj).run();
                ((uub) obj2).p0();
                break;
            case 20:
                mvb mvbVar = (mvb) obj;
                nvb nvbVar = ((evb) obj2).d;
                jm8 currentPeerView = nvbVar.r0.getCurrentPeerView();
                if (currentPeerView != null && (ql8Var = currentPeerView.G0) != null && (u50Var = nvbVar.J0) != null && ((mvb) u50Var.c) == mvbVar) {
                    ql8Var.invalidate();
                    break;
                }
                break;
            case 21:
                cq7.w1(((yxb) obj2).a.a).B5((TLRPC.EmojiStatus) obj, null);
                break;
            case 22:
                ((jq3) obj2).a((TLRPC.Chat) obj);
                break;
            case 23:
                c7c c7cVar = (c7c) obj2;
                c7cVar.b((File) obj, c7cVar.l0);
                cn.g3(new zt4(c7cVar, r3));
                break;
            case 24:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                d7c.w = str;
                if (str == null) {
                    d7c.w = String.format("(%.06f, %.06f)", Double.valueOf(d7c.x), Double.valueOf(d7c.y));
                }
                d7c.v1();
                un9 un9Var = themeActivity.b;
                if (un9Var != null && (en9Var = (en9) un9Var.N(themeActivity.c0)) != null) {
                    View view2 = en9Var.a;
                    if (view2 instanceof u5c) {
                        ((u5c) view2).c(uo6.M0(2131753735, "AutoNightUpdateLocation"), d7c.w, false, false);
                        break;
                    }
                }
                break;
            case 25:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().Y4(true);
                if (view3 instanceof a4c) {
                    ((a4c) view3).setChecked(themeActivity2.getMessagesController().m5());
                    break;
                }
                break;
            case 26:
                y9c y9cVar = (y9c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (y9cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    y9cVar.F0.c(y9cVar.P0[0]);
                    break;
                }
                break;
            case 27:
                ((hac) obj2).i0((TLRPC.TL_theme) obj);
                break;
            case 28:
                ((hac) obj2).h0((String) obj);
                break;
            default:
                ((f) obj2).I1((c7c) obj);
                break;
        }
    }
}
