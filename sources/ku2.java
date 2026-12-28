// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ku2 extends au2 {
    public final /* synthetic */ byte d;
    public final Object e;
    public final int f;
    public volatile Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku2(String str, Set set, int i, byte b) {
        super(str);
        this.d = b;
        switch (b) {
            case 1:
                super(str);
                Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(set));
                this.e = unmodifiableSet;
                this.f = i;
                this.g = unmodifiableSet;
                break;
            default:
                Set unmodifiableSet2 = DesugarCollections.unmodifiableSet(new HashSet(set));
                this.e = unmodifiableSet2;
                this.f = i;
                this.g = unmodifiableSet2;
                break;
        }
    }

    @Override // au2
    public final boolean b(SharedPreferences.Editor editor, y9c y9cVar) {
        String str;
        switch (this.d) {
            case 0:
                if (y9cVar instanceof z9c) {
                    z9c z9cVar = (z9c) y9cVar;
                    HashSet hashSet = new HashSet();
                    int size = z9cVar.value.size();
                    for (int i = 0; i < size; i++) {
                        y9c y9cVar2 = z9cVar.value.get(i);
                        if (y9cVar2 instanceof cac) {
                            double d = ((cac) y9cVar2).value;
                            if (d == Math.rint(d) && Math.abs(d) < 9.223372036854776E18d) {
                                hashSet.add(Long.valueOf((long) d));
                            }
                        } else if (y9cVar2 instanceof eac) {
                            String str2 = ((eac) y9cVar2).value;
                            Long l = null;
                            if (str2 != null) {
                                try {
                                    l = Long.valueOf(Long.parseLong(str2));
                                } catch (NumberFormatException unused) {
                                }
                            }
                            if (l != null) {
                                hashSet.add(l);
                            }
                        }
                    }
                    if (!hashSet.equals((Set) this.g)) {
                        this.g = DesugarCollections.unmodifiableSet(hashSet);
                        HashSet hashSet2 = new HashSet();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            hashSet2.add(Long.toString(((Long) it.next()).longValue()));
                        }
                        editor.putStringSet(e(), hashSet2);
                        break;
                    }
                }
                break;
            case 1:
                if (y9cVar instanceof z9c) {
                    z9c z9cVar2 = (z9c) y9cVar;
                    HashSet hashSet3 = new HashSet();
                    int size2 = z9cVar2.value.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        y9c y9cVar3 = z9cVar2.value.get(i2);
                        if ((y9cVar3 instanceof eac) && (str = ((eac) y9cVar3).value) != null) {
                            hashSet3.add(str);
                        }
                    }
                    if (!hashSet3.equals((Set) this.g)) {
                        this.g = DesugarCollections.unmodifiableSet(hashSet3);
                        editor.putStringSet(e(), new HashSet<>(hashSet3));
                        break;
                    }
                }
                break;
            default:
                if (y9cVar instanceof eac) {
                    String str3 = ((eac) y9cVar).value;
                    if (!TextUtils.equals(str3, (String) this.g)) {
                        this.g = str3;
                        editor.putString(e(), str3);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // au2
    public final boolean c(SharedPreferences.Editor editor) {
        switch (this.d) {
            case 0:
                if (this.f == 2 && !((Set) this.g).equals((Set) this.e)) {
                    this.g = (Set) this.e;
                    editor.remove(e());
                    break;
                }
                break;
            case 1:
                if (this.f == 2 && !((Set) this.g).equals((Set) this.e)) {
                    this.g = (Set) this.e;
                    editor.remove(e());
                    break;
                }
                break;
            default:
                if (this.f == 2 && !TextUtils.equals((String) this.g, (String) this.e)) {
                    this.g = (String) this.e;
                    editor.remove(e());
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[SYNTHETIC] */
    @Override // au2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(SharedPreferences sharedPreferences) {
        Long valueOf;
        switch (this.d) {
            case 0:
                try {
                    Set<String> stringSet = sharedPreferences.getStringSet(e(), null);
                    if (stringSet == null) {
                        this.g = (Set) this.e;
                        break;
                    } else {
                        HashSet hashSet = new HashSet();
                        for (String str : stringSet) {
                            if (str != null) {
                                try {
                                    valueOf = Long.valueOf(Long.parseLong(str));
                                } catch (NumberFormatException unused) {
                                }
                                if (valueOf == null) {
                                    hashSet.add(valueOf);
                                }
                            }
                            valueOf = null;
                            if (valueOf == null) {
                            }
                        }
                        this.g = DesugarCollections.unmodifiableSet(hashSet);
                        break;
                    }
                } catch (ClassCastException e) {
                    tg4.g(e, true);
                    this.g = (Set) this.e;
                }
            case 1:
                try {
                    Set<String> stringSet2 = sharedPreferences.getStringSet(e(), null);
                    this.g = stringSet2 == null ? (Set) this.e : DesugarCollections.unmodifiableSet(new HashSet(stringSet2));
                    break;
                } catch (ClassCastException e2) {
                    tg4.g(e2, true);
                    this.g = (Set) this.e;
                    return;
                }
            default:
                try {
                    this.g = sharedPreferences.getString(e(), (String) this.e);
                    break;
                } catch (ClassCastException e3) {
                    tg4.g(e3, true);
                    this.g = (String) this.e;
                    return;
                }
        }
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return this.a + "=" + ((Set) this.g);
            case 1:
                return this.a + "=" + ((Set) this.g);
            default:
                return this.a + "=" + ((String) this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku2(int i, String str, String str2) {
        super(str);
        this.d = (byte) 2;
        this.e = str2;
        this.f = i;
        this.g = str2;
    }
}
