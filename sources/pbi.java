// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class pbi {
    public static boolean a(wud wudVar, String str) {
        String str2;
        String str3;
        ocd ocdVar = wudVar.content_url;
        String concat = "https://nft.fragment.com/".concat(str);
        if (ocdVar != null && (str3 = ocdVar.url) != null && str3.startsWith(concat)) {
            return true;
        }
        ocd ocdVar2 = wudVar.image;
        return (ocdVar2 == null || (str2 = ocdVar2.url) == null || !str2.startsWith("https://nft.fragment.com/".concat(str))) ? false : true;
    }
}
