// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class jb1 implements a46, Serializable {
    public static final Object NO_RECEIVER = ib1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient a46 reflected;
    private final String signature;

    public jb1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // a46
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // a46
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public a46 compute() {
        a46 a46Var = this.reflected;
        if (a46Var != null) {
            return a46Var;
        }
        a46 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public a46 computeReflected() {
        pi9.a.getClass();
        return this;
    }

    @Override // z36
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public b46 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return pi9.a(cls);
        }
        pi9.a.getClass();
        return new d58(cls);
    }

    @Override // a46
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract a46 getReflected();

    @Override // a46
    public f46 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // a46
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // a46
    public g46 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // a46
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // a46
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // a46
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
