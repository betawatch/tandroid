// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class pci {
    public static boolean a(bvd bvdVar, String str) {
        String str2;
        String str3;
        scd scdVar = bvdVar.content_url;
        String concat = "https://nft.fragment.com/".concat(str);
        if (scdVar != null && (str3 = scdVar.url) != null && str3.startsWith(concat)) {
            return true;
        }
        scd scdVar2 = bvdVar.image;
        return (scdVar2 == null || (str2 = scdVar2.url) == null || !str2.startsWith("https://nft.fragment.com/".concat(str))) ? false : true;
    }
}
