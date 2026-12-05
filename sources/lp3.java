// default package

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp3 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lp3(mp3 mp3Var, boolean z, float[] fArr, long j, int i) {
        this.e = mp3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TL_stories.StoryItem storyItem;
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        SQLiteCursor queryFinalized;
        Throwable th;
        byte b = this.a;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        udb a = null;
        long j = this.c;
        int i = this.b;
        boolean z = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                mp3 mp3Var = (mp3) obj2;
                float[] fArr = (float[]) obj;
                ExecutorService executorService = DictationLid.a;
                mp3Var.a(z ? fArr : null, j, i);
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TL_stories.TL_stories_stories) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= tL_stories_stories.stories.size()) {
                            storyItem = null;
                        } else if (tL_stories_stories.stories.get(i2).id == i) {
                            storyItem = tL_stories_stories.stories.get(i2);
                        } else {
                            i2++;
                        }
                    }
                    if (storyItem != null) {
                        storyItem.dialogId = j;
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            if (Q instanceof rl3) {
                                try {
                                    a = udb.a(((rl3) Q).F0.h);
                                } catch (Exception unused) {
                                }
                            }
                            udb udbVar = a;
                            Q.getOrCreateStoryViewer().z();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Long.valueOf(j));
                            if (z) {
                                Q.getOrCreateStoryViewer().w1 = true;
                            }
                            Q.getOrCreateStoryViewer().K(launchActivity, storyItem, arrayList, 0, null, null, udbVar, false);
                            return;
                        }
                        return;
                    }
                }
                c41.Y().Q(R.raw.error, 36, ag6.M0(2131744201, null)).k(false);
                return;
            case 2:
                ak7 ak7Var = (ak7) obj2;
                String str2 = (String) obj;
                if (z) {
                    try {
                        sQLiteDatabase = ak7Var.b;
                        sb = new StringBuilder();
                        Locale locale = Locale.US;
                    } catch (SQLiteException e) {
                        e = e;
                        queryFinalized = null;
                        e.printStackTrace();
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        queryFinalized = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized != null) {
                        }
                        throw th;
                    }
                    try {
                        sb.append("SELECT " + str2 + " FROM dialogs WHERE did = ");
                        sb.append(j);
                        queryFinalized = sQLiteDatabase.queryFinalized(sb.toString(), new Object[0]);
                        try {
                            try {
                                r1 = queryFinalized.next() ? Math.max(0, queryFinalized.intValue(0)) : 0;
                                queryFinalized.dispose();
                            } catch (SQLiteException e2) {
                                e = e2;
                                e.printStackTrace();
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (queryFinalized == null) {
                                    queryFinalized.dispose();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (queryFinalized != null) {
                                queryFinalized.dispose();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        queryFinalized = null;
                        e.printStackTrace();
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized == null) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        queryFinalized = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized != null) {
                        }
                        throw th;
                    }
                }
                int i3 = r1 + i;
                SQLiteDatabase sQLiteDatabase2 = ak7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("UPDATE dialogs SET " + str2 + " = ? WHERE did = ?");
                try {
                    executeFast.bindInteger(1, i3);
                    executeFast.bindLong(2, j);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (SQLiteException e4) {
                    e = e4;
                    sQLitePreparedStatement = executeFast;
                    queryFinalized = null;
                    e.printStackTrace();
                    if (sQLitePreparedStatement != null) {
                    }
                    if (queryFinalized == null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    queryFinalized = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (queryFinalized != null) {
                    }
                    throw th;
                }
            case 3:
                ((ak7) obj2).F1(this.c, (List) obj, this.d, true, this.b);
                return;
            default:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                fkc fkcVar = (fkc) obj;
                if (tL_error != null && z && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text)) {
                    es7.e(i).g.remove(Long.valueOf(j));
                }
                fkcVar.a(tL_error);
                return;
        }
    }

    public /* synthetic */ lp3(ak7 ak7Var, long j, List list, boolean z, int i) {
        this.e = ak7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ lp3(ak7 ak7Var, boolean z, String str, long j, int i, String str2) {
        this.e = ak7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ lp3(TLRPC.TL_error tL_error, boolean z, int i, long j, fkc fkcVar) {
        this.e = tL_error;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = fkcVar;
    }

    public /* synthetic */ lp3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
