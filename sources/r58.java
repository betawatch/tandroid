// default package

import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.RingtoneManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r58 {
    public final int a;

    public r58(int i) {
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(c6c c6cVar, SharedPreferences.Editor editor, long j, long j2, int i) {
        String str;
        String str2;
        String str3;
        c6c c6cVar2;
        String str4;
        if (c6cVar == null) {
            return;
        }
        if (j != 0) {
            String p = c58.p(j, j2, true);
            str = w50.i("sound_", p);
            str3 = w50.i("sound_path_", p);
            str2 = w50.i("sound_document_id_", p);
        } else if (i == 0) {
            str = "GroupSound";
            str2 = "GroupSoundDocId";
            str3 = "GroupSoundPath";
        } else if (i == 3) {
            str = "StoriesSound";
            str2 = "StoriesSoundDocId";
            str3 = "StoriesSoundPath";
        } else if (i == 1) {
            str = "GlobalSound";
            str2 = "GlobalSoundDocId";
            str3 = "GlobalSoundPath";
        } else if (i == 4 || i == 5) {
            str = "ReactionSound";
            str2 = "ReactionSoundDocId";
            str3 = "ReactionSoundPath";
        } else {
            str = "ChannelSound";
            str2 = "ChannelSoundDocId";
            str3 = "ChannelSoundPath";
        }
        String str5 = str3;
        String str6 = str;
        String str7 = str2;
        if (c6cVar instanceof e6c) {
            e6c e6cVar = (e6c) c6cVar;
            if ("Default".equalsIgnoreCase(e6cVar.data)) {
                c6cVar2 = new d6c();
            } else if ("NoSound".equalsIgnoreCase(e6cVar.data)) {
                c6cVar2 = new f6c();
            } else {
                String str8 = e6cVar.title;
                if (str8 != null) {
                    try {
                        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
                        ringtoneManager.setType(2);
                        Cursor cursor = ringtoneManager.getCursor();
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(1);
                            str4 = cursor.getString(2) + "/" + cursor.getString(0);
                            if (str8.equalsIgnoreCase(string)) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                }
                str4 = null;
                if (str4 == null) {
                    return;
                } else {
                    e6cVar.data = str4;
                }
            }
            if (!(c6cVar2 instanceof d6c)) {
                editor.putString(str6, "Default");
                editor.putString(str5, "Default");
                editor.remove(str7);
                return;
            }
            if (c6cVar2 instanceof f6c) {
                editor.putString(str6, "NoSound");
                editor.putString(str5, "NoSound");
                editor.remove(str7);
                return;
            } else {
                if (c6cVar2 instanceof e6c) {
                    e6c e6cVar2 = (e6c) c6cVar2;
                    editor.putString(str6, e6cVar2.title);
                    editor.putString(str5, e6cVar2.data);
                    editor.remove(str7);
                    return;
                }
                if (c6cVar2 instanceof g6c) {
                    g6c g6cVar = (g6c) c6cVar2;
                    editor.putLong(str7, g6cVar.id);
                    q57.e0(this.a).D0.g(true);
                    q57.e0(this.a).D0.c(g6cVar.id);
                    return;
                }
                return;
            }
        }
        c6cVar2 = c6cVar;
        if (!(c6cVar2 instanceof d6c)) {
        }
    }

    public final SharedPreferences b() {
        return kq7.w1(this.a).c4;
    }

    public final int c(int i, long j, long j2, String str) {
        String p = c58.p(j, j2, true);
        SharedPreferences b = b();
        StringBuilder sb = new StringBuilder(str);
        sb.append(p);
        return b.contains(sb.toString()) ? qz6.g(str, p, b(), i) : qz6.g(str, c58.p(j, 0L, true), b(), i);
    }

    public final long d(long j, long j2) {
        String p = c58.p(j, j2, true);
        if (b().contains("sound_document_id_" + p)) {
            return b().getLong("sound_document_id_" + p, 0L);
        }
        String p2 = c58.p(j, 0L, true);
        return b().getLong("sound_document_id_" + p2, 0L);
    }

    public final boolean e(long j, long j2) {
        String p = c58.p(j, j2, false);
        if (b().contains("custom_" + p)) {
            return b().getBoolean("custom_" + p, false);
        }
        String p2 = c58.p(j, 0L, false);
        return b().getBoolean("custom_" + p2, false);
    }

    public final String f(long j, long j2) {
        String p = c58.p(j, j2, false);
        if (b().contains("sound_path_" + p)) {
            return b().getString("sound_path_" + p, null);
        }
        String p2 = c58.p(j, 0L, false);
        return b().getString("sound_path_" + p2, null);
    }
}
