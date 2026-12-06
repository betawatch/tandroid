// default package

import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class geb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ geb(adb adbVar, LongSparseIntArray longSparseIntArray) {
        this.a = (byte) 1;
        this.b = adbVar;
        this.c = longSparseIntArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0241  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        n94 n94Var;
        kc8 kc8Var;
        f40 f40Var;
        md9 md9Var;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                adb adbVar = (adb) obj;
                gk7 gk7Var = ((heb) obj2).b;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    gk7Var.p(e, true);
                }
                ul.e3(new geb(adbVar, longSparseIntArray));
                break;
            case 1:
                ((adb) obj).a((LongSparseIntArray) obj2);
                break;
            case 2:
                ((heb) obj2).f((adb) obj);
                break;
            case 3:
                ((adb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                if (!((sw0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 5:
                sw0 sw0Var = (sw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((geb) sw0Var.d).run();
                ieb iebVar = (ieb) sw0Var.e;
                if (iebVar != null) {
                    iebVar.K();
                    break;
                }
                break;
            case 6:
                jeb jebVar = (jeb) obj2;
                View view = (View) obj;
                jebVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                z51 z51Var = jebVar.H;
                if (z51Var != null) {
                    z51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                jebVar.N = false;
                jebVar.e();
                break;
            case 7:
                xeb xebVar = (xeb) obj2;
                eb6 eb6Var = (eb6) obj;
                eb6 eb6Var2 = xebVar.a;
                if (eb6Var == eb6Var2 && eb6Var2 != null) {
                    CharacterStyle characterStyle = eb6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        yeb yebVar = xebVar.v;
                        ab6 ab6Var = xebVar.c;
                        Objects.requireNonNull(ab6Var);
                        yebVar.L.H((URLSpan) characterStyle, yebVar, new rcb(ab6Var, (byte) 7));
                        xebVar.a = null;
                        break;
                    }
                }
                break;
            case 8:
                jfb jfbVar = (jfb) obj2;
                uo3 uo3Var = (uo3) obj;
                if (uo3Var != null) {
                    jfb.z = jfbVar.b;
                    jfb.A = uo3Var;
                }
                if (!jfbVar.h) {
                    jfbVar.f = uo3Var;
                    if (uo3Var != null && (runnable = jfbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 9:
                ufb ufbVar = (ufb) obj2;
                TLObject tLObject = (TLObject) obj;
                ufbVar.e1 = 0;
                if (tLObject instanceof Vector) {
                    ufbVar.V0 = new ArrayList();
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
                            ufbVar.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            case 10:
                jgb jgbVar = (jgb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                if (tLObject2 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject2;
                    qh7.s1(jgbVar.a).k4(webpagepreview.users, false);
                    qh7.s1(jgbVar.a).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            jgbVar.X1 = webPage;
                            if (jgb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = jgbVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                jgbVar.W1 = j;
                                jgbVar.X1 = null;
                                jgbVar.Y1 = j != 0;
                                n94Var = jgbVar.O1;
                                if (n94Var != null) {
                                    n94Var.O(true);
                                    break;
                                }
                            } else {
                                jgbVar.W1 = 0L;
                            }
                        } else {
                            jgbVar.X1 = null;
                            jgbVar.W1 = 0L;
                        }
                        j = 0;
                        jgbVar.Y1 = j != 0;
                        n94Var = jgbVar.O1;
                        if (n94Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                jgbVar.Y1 = j != 0;
                n94Var = jgbVar.O1;
                if (n94Var != null) {
                }
                break;
            case 11:
                jgb jgbVar2 = (jgb) obj2;
                TextView textView = (TextView) obj;
                ClipboardManager clipboardManager = (ClipboardManager) jgbVar2.getContext().getSystemService("clipboard");
                gw3 gw3Var = jgbVar2.P1.d;
                r2 = ((TextUtils.isEmpty(gw3Var.getText()) || TextUtils.equals(gw3Var.getText(), "https://") || TextUtils.isEmpty(gw3Var.getText().toString())) && clipboardManager != null && clipboardManager.hasPrimaryClip()) ? (byte) 1 : (byte) 0;
                er8.t(textView.animate().alpha(r2 != 0 ? 1.0f : 0.0f).scaleX(r2 != 0 ? 1.0f : 0.7f).scaleY(r2 == 0 ? 0.7f : 1.0f), n63.h, 300L);
                break;
            case 12:
                mgb mgbVar = (mgb) obj2;
                uk5 uk5Var = (uk5) obj;
                mgbVar.d.removeView(uk5Var);
                if (uk5Var == mgbVar.c) {
                    mgbVar.b = null;
                    mgbVar.invalidate();
                    mgbVar.b(false);
                    break;
                }
                break;
            case 13:
                ohb ohbVar = (ohb) obj2;
                HashMap h0 = ((gk7) obj).h0();
                if (!h0.isEmpty()) {
                    ul.e3(new geb(ohbVar, h0, (byte) 14));
                    break;
                }
                break;
            case 14:
                ohb ohbVar2 = (ohb) obj2;
                HashMap hashMap = (HashMap) obj;
                HashMap hashMap2 = ohbVar2.F1;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    ohbVar2.F1 = hashMap2;
                }
                hashMap2.putAll(hashMap);
                break;
            case 15:
                g61 g61Var = (g61) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (g61Var != null) {
                    g61Var.setLoading(false);
                }
                runnable3.run();
                break;
            case 16:
                kjb kjbVar = (kjb) obj2;
                kjbVar.d(false);
                ul.r(kjbVar.h2);
                kjbVar.h2 = null;
                kjbVar.T1 = false;
                ((Runnable) obj).run();
                break;
            case 17:
                ((geb) obj).run();
                ((kjb) obj2).p0();
                break;
            case 18:
                ckb ckbVar = (ckb) obj;
                dkb dkbVar = ((ujb) obj2).d;
                dd8 currentPeerView = dkbVar.o0.getCurrentPeerView();
                if (currentPeerView != null && (kc8Var = currentPeerView.C0) != null && (f40Var = dkbVar.G0) != null && ((ckb) f40Var.c) == ckbVar) {
                    kc8Var.invalidate();
                    break;
                }
                break;
            case 19:
                qh7.s1(((nmb) obj2).a.a).w5((TLRPC.EmojiStatus) obj, null);
                break;
            case 20:
                ((cm3) obj2).a((TLRPC.Chat) obj);
                break;
            case 21:
                rvb rvbVar = (rvb) obj2;
                rvbVar.b((File) obj, rvbVar.i0);
                ul.e3(new io4(rvbVar, r2));
                break;
            case 22:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                svb.w = str;
                if (str == null) {
                    svb.w = String.format("(%.06f, %.06f)", Double.valueOf(svb.x), Double.valueOf(svb.y));
                }
                svb.w1();
                ce9 ce9Var = themeActivity.b;
                if (ce9Var != null && (md9Var = (md9) ce9Var.L(themeActivity.Z)) != null) {
                    View view2 = md9Var.a;
                    if (view2 instanceof iub) {
                        ((iub) view2).c(fg6.M0(2131753766, "AutoNightUpdateLocation"), svb.w, false, false);
                        break;
                    }
                }
                break;
            case 23:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view3 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view3 instanceof osb) {
                    ((osb) view3).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 24:
                jyb jybVar = (jyb) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (jybVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    jybVar.C0.c(jybVar.M0[0]);
                    break;
                }
                break;
            case 25:
                ((syb) obj2).b0((TLRPC.TL_theme) obj);
                break;
            case 26:
                ((syb) obj2).a0((String) obj);
                break;
            case 27:
                ((f) obj2).G1((rvb) obj);
                break;
            case 28:
                c0c c0cVar = (c0c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (c0cVar.k && !c0cVar.i) {
                    c0cVar.d.add(new b0c(c0cVar, bitmap));
                    c0cVar.k = false;
                    c0cVar.n.invalidate();
                    break;
                }
                break;
            default:
                ul.g((String) obj);
                ((f1c) obj2).b(true);
                break;
        }
    }

    public /* synthetic */ geb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
